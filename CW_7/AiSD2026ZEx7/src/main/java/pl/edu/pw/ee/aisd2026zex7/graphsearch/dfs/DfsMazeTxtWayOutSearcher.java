package pl.edu.pw.ee.aisd2026zex7.graphsearch.dfs;

import java.util.ArrayDeque;
import java.util.Deque;
import pl.edu.pw.ee.aisd2026zex7.graphsearch.common.MazeTxtWayOutSearcher;

public class DfsMazeTxtWayOutSearcher extends MazeTxtWayOutSearcher {

    @Override
    protected int findWayOutOfMaze(int[][] maze, int startX, int startY) {
        if (maze == null || maze.length == 0 || maze[0].length == 0)
            return -1;

        int rows = maze.length;
        int cols = maze[0].length;

        if (startX < 0 || startX >= cols || startY < 0 || startY >= rows || maze[startY][startX] == 1)
            return -1;

        boolean[][] visited = new boolean[rows][cols];
        int[][] distance = new int[rows][cols];
        distance[startY][startX] = 1;

        Deque<int[]> stack = new ArrayDeque<>();
        stack.push(new int[]{startX, startY});
        int[][] directions = {{0, -1}, {-1, 0}, {0, 1}, {1, 0}};

        while (!stack.isEmpty()) {
            int[] current = stack.pop();
            int x = current[0];
            int y = current[1];

            if (x < 0 || x >= cols || y < 0 || y >= rows)
                continue;
            if (maze[y][x] == 1 || visited[y][x])
                continue;

            visited[y][x] = true;

            if ((x != startX || y != startY)
                    && (x == 0 || x == cols - 1 || y == 0 || y == rows - 1))
                return distance[y][x];

            for (int i = directions.length - 1; i >= 0; i--) {
                int[] dir = directions[i];
                int nextX = x + dir[0];
                int nextY = y + dir[1];

                if (nextX >= 0 && nextX < cols && nextY >= 0 && nextY < rows
                        && maze[nextY][nextX] == 0 && !visited[nextY][nextX]) {
                    distance[nextY][nextX] = distance[y][x] + 1;
                    stack.push(new int[]{nextX, nextY});
                }
            }
        }

        return -1;
    }
}
