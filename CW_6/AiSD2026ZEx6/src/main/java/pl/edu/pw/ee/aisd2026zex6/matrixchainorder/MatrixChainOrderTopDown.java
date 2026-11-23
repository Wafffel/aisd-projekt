package pl.edu.pw.ee.aisd2026zex6.matrixchainorder;

public class MatrixChainOrderTopDown extends MatrixChainOrder {

    @Override
    public MatrixChainOrderResult findOptimalOrder(int[] matrixSizes) {
        validateInput(matrixSizes);

        int numOfMatrices = matrixSizes.length - 1;
        int[][] costCounters = initCostCounters(numOfMatrices + 1);
        int minMultiplyCost = findOptimalOrderCost(
                costCounters,
                matrixSizes,
                1,
                numOfMatrices);

        return new MatrixChainOrderResult(minMultiplyCost);
    }

    private int[][] initCostCounters(int size) {
        int[][] costCounters = new int[size][size];

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                costCounters[i][j] = Integer.MAX_VALUE;
            }
        }

        return costCounters;
    }

    private int findOptimalOrderCost(
            int[][] costCounters,
            int[] matrixSizes,
            int startIndex,
            int endIndex) {
        if (costCounters[startIndex][endIndex] != Integer.MAX_VALUE) {
            return costCounters[startIndex][endIndex];
        }

        if (startIndex == endIndex) {
            costCounters[startIndex][endIndex] = 0;
            return 0;
        }

        for (int pivotIndex = startIndex; pivotIndex < endIndex; pivotIndex++) {
            int subMatricesCost = findOptimalOrderCost(
                    costCounters, matrixSizes, startIndex, pivotIndex)
                    + findOptimalOrderCost(
                    costCounters, matrixSizes, pivotIndex + 1, endIndex);
            int currentMultiplyCost = matrixSizes[startIndex - 1]
                    * matrixSizes[pivotIndex]
                    * matrixSizes[endIndex];
            int calculationCost = subMatricesCost + currentMultiplyCost;

            if (calculationCost < costCounters[startIndex][endIndex]) {
                costCounters[startIndex][endIndex] = calculationCost;
            }
        }

        return costCounters[startIndex][endIndex];
    }
}
