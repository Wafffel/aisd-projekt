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
        
        if (startX < 0 || startX >= rows || startY < 0 || startY >= cols || maze[startX][startY] == 1)
            return -1;
        
        boolean visited[][] = new boolean[rows][cols];
        visited[startX][startY] = true;
        int counter = 1;
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{startX, startY});
        int directions[][] = {{-1, 0}, {0, -1}, {1, 0}, {0, 1}};
        
        while (!queue.isEmpty()) {
            for (int[] dir : directions) {
                //TODO: add code
            }
        } 
                    
        return 0; // TODO: remove
    }

}
