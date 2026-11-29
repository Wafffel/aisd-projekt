package pl.edu.pw.ee.aisd2026zex7.graphsearch.bfs;

import java.util.LinkedList;
import java.util.Queue;
import pl.edu.pw.ee.aisd2026zex7.graphsearch.common.MazeTxtWayOutSearcher;

public class BfsMazeTxtWayOutSearcher extends MazeTxtWayOutSearcher {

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
        visited[startY][startX] = true;
        distance[startY][startX] = 1;

        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{startX, startY});
        int[][] directions = {{0, -1}, {-1, 0}, {0, 1}, {1, 0}};

        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int x = current[0];
            int y = current[1];

            if ((x != startX || y != startY)
                    && (x == 0 || x == cols - 1 || y == 0 || y == rows - 1))
                return distance[y][x];

            for (int[] dir : directions) {
                int nextX = x + dir[0];
                int nextY = y + dir[1];

                if (nextX < 0 || nextX >= cols || nextY < 0 || nextY >= rows)
                    continue;
                if (maze[nextY][nextX] == 1 || visited[nextY][nextX])
                    continue;

                visited[nextY][nextX] = true;
                distance[nextY][nextX] = distance[y][x] + 1;
                queue.offer(new int[]{nextX, nextY});
            }
        }

        return -1;
    }
}
