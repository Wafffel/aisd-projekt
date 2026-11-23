package pl.edu.pw.ee.aisd2026zex6.performance;

import org.junit.jupiter.api.Test;
import pl.edu.pw.ee.aisd2026zex6.matrixchainorder.MatrixChainOrder;
import pl.edu.pw.ee.aisd2026zex6.matrixchainorder.MatrixChainOrderBottomUp;
import pl.edu.pw.ee.aisd2026zex6.matrixchainorder.MatrixChainOrderRecursive;
import pl.edu.pw.ee.aisd2026zex6.matrixchainorder.MatrixChainOrderTopDown;
import pl.edu.pw.ee.aisd2026zex6.rodcuttingproblem.RodCutter;
import pl.edu.pw.ee.aisd2026zex6.rodcuttingproblem.RodCutterBottomUp;
import pl.edu.pw.ee.aisd2026zex6.rodcuttingproblem.RodCutterRecursive;
import pl.edu.pw.ee.aisd2026zex6.rodcuttingproblem.RodCutterTopDown;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class PerformanceMeasurementTest {

    private static final long LIMIT_NANOSECONDS = 4_000_000_000L;

    @Test
    public void measureRodCuttingImplementations() {
        measureRodCutting("Rekurencyjna", new RodCutterRecursive());
        measureRodCutting("Zstępująca", new RodCutterTopDown());
        measureRodCutting("Wstępująca", new RodCutterBottomUp());
    }

    @Test
    public void measureMatrixChainImplementations() {
        measureMatrixChain("Rekurencyjna", new MatrixChainOrderRecursive());
        measureMatrixChain("Zstępująca", new MatrixChainOrderTopDown());
        measureMatrixChain("Wstępująca", new MatrixChainOrderBottomUp());
    }

    private void measureRodCutting(String implementationName, RodCutter cutter) {
        int previousProblemSize = 0;
        int problemSize = 5;
        MeasurementResult measurement;

        while (true) {
            int problemSizeForMeasurement = problemSize;
            int[] prices = createRodPrices(problemSizeForMeasurement);
            measurement = measure(
                    () -> cutter.cutRod(prices, problemSizeForMeasurement));

            if (!isWithinLimit(measurement)) {
                printStoppedResult("cięcia pręta", implementationName,
                        previousProblemSize, problemSize, measurement);
                return;
            }

            printResult("cięcia pręta", implementationName,
                    problemSize, problemSize, measurement.elapsedNanoseconds);

            previousProblemSize = problemSize;
            problemSize *= 1.2;
        }

    }

    private void measureMatrixChain(String implementationName, MatrixChainOrder matrixChain) {
        int previousProblemSize = 0;
        int numberOfMatrices = 5;
        MeasurementResult measurement;

        while (true) {
            int numberOfMatricesForMeasurement = numberOfMatrices;
            int[] matrixSizes = createMatrixSizes(numberOfMatricesForMeasurement);
            measurement = measure(
                    () -> matrixChain.findOptimalOrder(matrixSizes));

            if (!isWithinLimit(measurement)) {
                printStoppedResult("mnożenia łańcucha macierzy", implementationName,
                        previousProblemSize, numberOfMatrices, measurement);
                return;
            }

            printResult("mnożenia łańcucha macierzy", implementationName,
                    numberOfMatrices, numberOfMatrices, measurement.elapsedNanoseconds);

            previousProblemSize = numberOfMatrices;
            numberOfMatrices *= 1.2;
        }

    }

    private boolean isWithinLimit(MeasurementResult measurement) {
        return !measurement.timedOut
                && !measurement.stackOverflow
                && measurement.elapsedNanoseconds < LIMIT_NANOSECONDS;
    }

    private MeasurementResult measure(CheckedOperation operation) {
        ExecutorService executor = Executors.newSingleThreadExecutor(runnable -> {
            Thread thread = new Thread(runnable);
            thread.setDaemon(true);
            return thread;
        });
        long startTime = System.nanoTime();
        Future<?> future = executor.submit(() -> operation.run());

        try {
            future.get(LIMIT_NANOSECONDS, TimeUnit.NANOSECONDS);
            return new MeasurementResult(
                    System.nanoTime() - startTime, false, false);
        } catch (TimeoutException exception) {
            future.cancel(true);
            return new MeasurementResult(LIMIT_NANOSECONDS, true, false);
        } catch (ExecutionException exception) {
            if (exception.getCause() instanceof StackOverflowError) {
                return new MeasurementResult(0, false, true);
            }
            throw new RuntimeException(exception.getCause());
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(exception);
        } finally {
            executor.shutdownNow();
        }
    }

    private int[] createRodPrices(int rodLength) {
        int[] prices = new int[rodLength];

        for (int i = 0; i < rodLength; i++) {
            prices[i] = i + 1;
        }

        return prices;
    }

    private int[] createMatrixSizes(int numberOfMatrices) {
        int[] matrixSizes = new int[numberOfMatrices + 1];

        for (int i = 0; i < matrixSizes.length; i++) {
            matrixSizes[i] = 2;
        }

        return matrixSizes;
    }

    private void printResult(
            String problemName,
            String implementationName,
            int problemSize,
            int measuredProblemSize,
            long measuredTime) {
        double seconds = measuredTime / 1_000_000_000.0;
        System.out.printf(
                "%s %s: N=%d, czas=%.3f s%n",
                implementationName, problemName, measuredProblemSize, seconds);
    }

    private void printStoppedResult(
            String problemName,
            String implementationName,
            int previousProblemSize,
            int problemSize,
            MeasurementResult measurement) {
        if (measurement.stackOverflow) {
            System.out.printf(
                    "%s %s: StackOverflow przy N=%d; poprzedni rozmiar N=%d.%n",
                    implementationName, problemName, problemSize, previousProblemSize);
        } else {
            System.out.printf(
                    "%s %s: granica 4 s przekroczona przy N=%d (poprzedni rozmiar N=%d).%n",
                    implementationName, problemName, problemSize, previousProblemSize);
        }
    }

    @FunctionalInterface
    private interface CheckedOperation {
        void run();
    }

    private static class MeasurementResult {
        private final long elapsedNanoseconds;
        private final boolean timedOut;
        private final boolean stackOverflow;

        private MeasurementResult(
                long elapsedNanoseconds,
                boolean timedOut,
                boolean stackOverflow) {
            this.elapsedNanoseconds = elapsedNanoseconds;
            this.timedOut = timedOut;
            this.stackOverflow = stackOverflow;
        }
    }
}
