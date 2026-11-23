package pl.edu.pw.ee.aisd2026zex6.matrixchainorder;

public class MatrixChainOrderExtendedResult extends MatrixChainOrderResult {

    private final int[][] solutions;

    public MatrixChainOrderExtendedResult(int minMultiplyCost, int[][] solutions) {
        super(minMultiplyCost);
        this.solutions = solutions;
    }

    public String reconstructOptimalSolutions() {
        if (solutions.length == 0) {
            return "";
        }

        return reconstruct(1, solutions[0].length - 1);
    }

    private String reconstruct(int startIndex, int endIndex) {
        if (startIndex == endIndex) {
            return "A" + startIndex;
        }

        int pivotIndex = solutions[startIndex][endIndex];
        String leftOrder = reconstruct(startIndex, pivotIndex);
        String rightOrder = reconstruct(pivotIndex + 1, endIndex);

        return "(" + leftOrder + rightOrder + ")";
    }

}
