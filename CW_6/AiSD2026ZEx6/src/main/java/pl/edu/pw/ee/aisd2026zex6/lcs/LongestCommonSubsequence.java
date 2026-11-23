package pl.edu.pw.ee.aisd2026zex6.lcs;

public class LongestCommonSubsequence {
    private enum Direction {
        top,
        left,
        diagonal
    }

    public String findLcs(String left, String top) {
        if (left == null || top == null) {
           throw new IllegalArgumentException("Arguments cannot be null");
        }

        int[][] values = new int[left.length()+1][top.length()+1];
        Direction[][] directions = new Direction[left.length()+1][top.length()+1];
        for (int i = 1; i < left.length()+1; i++) {
            for (int j = 1; j < top.length()+1; j++) {
                if (left.charAt(i-1) == top.charAt(j-1)) {
                    values[i][j] = values[i-1][j-1]+1;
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

        StringBuilder result = new StringBuilder();
        int i = left.length();
        int j = top.length();
        int counter = values[i][j];

        while (counter > 0) {
            if (directions[i][j] == Direction.diagonal) {
                result.append(left.charAt(i - 1));
                i--;
                j--;
                counter--;
            } else if (directions[i][j] == Direction.left) {
                j--;
            } else {
                i--;
            }
        }

        return result.reverse().toString();
    }
}