package pl.edu.pw.ee.aisd2026zex1.sorters.performance.table;

import static java.lang.String.format;
import static org.assertj.core.api.Assertions.assertThat;
import static pl.edu.pw.ee.aisd2026zex1.sorters.utils.Generators.createRandomData;

import java.util.Arrays;
import org.junit.jupiter.api.Test;
import pl.edu.pw.ee.aisd2026zex1.sorters.quicksort.iterative.improvements.QuickSortIterativeWithInSort;

public class QuickSortInsertionThresholdPerformanceTest<T extends Comparable<T>> {

    private static final int DATA_SIZE = 20_000;
    private static final int FIRST_THRESHOLD = 2;
    private static final int LAST_THRESHOLD = 100;
    private static final int THRESHOLD_STEP = 1;
    private static final int MEASUREMENTS = 100;

    @Test
    public void runPerformanceTest() {
        measureThresholds((T[]) createRandomData(DATA_SIZE));
    }

    private void measureThresholds(T[] originalData) {
        for (int threshold = FIRST_THRESHOLD; threshold <= LAST_THRESHOLD; threshold += THRESHOLD_STEP) {
            QuickSortIterativeWithInSort<T> sorter = new QuickSortIterativeWithInSort<>(threshold);
            long totalTime = 0;

            for (int measurement = 0; measurement < MEASUREMENTS; measurement++) {
                T[] data = Arrays.copyOf(originalData, originalData.length);
                long start = System.nanoTime();
                sorter.sort(data);
                totalTime += System.nanoTime() - start;

                assertThat(data).isSorted();
            }

            long averageTime = totalTime / MEASUREMENTS;
            System.out.println(format("%d | %d",
                    threshold, averageTime));
        }
    }
}