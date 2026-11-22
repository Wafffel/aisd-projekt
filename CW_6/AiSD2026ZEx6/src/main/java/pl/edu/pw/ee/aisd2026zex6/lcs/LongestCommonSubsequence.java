package pl.edu.pw.ee.aisd2026zex6.lcs;

public class LongestCommonSubsequence {
    private enum Direction {
        top,
        left,
        diagonal
    }

    public String findLcs(String left, String top) {
        int[][] values = new int[left.length()+1][top.length()+1];
        Direction[][] directions = new Direction[left.length()+1][top.length()+1];
        for (int i = 1; i < left.length()+1; i++) {
            for (int j = 1; j < top.length()+1; j++) {
                if (left.charAt(i) == top.charAt(j)) {
                    values[i][j] = values[i-1][j-1]++;
                    directions[i][j] = Direction.diagonal;
                } else if (values[i][j-1] > values[i-1][j]) {
                    values[i][j] = values[i][j-1];
                    directions[i][j] = Direction.left;
                } else {
                    values[i][j] = values[i-1][j];
                    directions[i][j] = Direction.top;
                }
            }
        }

        String result = "";
        int i = left.length()+1;
        int j = top.length()+1;
        int counter = values[i][j];
        while (counter > 0) {
            break;
            // TODO add getting string from values and directions
        }
        return null; // TODO add return
    }
}