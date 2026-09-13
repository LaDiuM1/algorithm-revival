package org.leetcode.medium;


import java.util.*;

/**
 * [54. Spiral Matrix] <a href="https://leetcode.com/problems/spiral-matrix/description/">54</a>
 */
class Solution4 {
    private record Node(int[] pos,
                        int dir) {
    }

    public List<Integer> spiralOrder(int[][] matrix) {
        int[][] dir = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

        List<Integer> result = new ArrayList<>();
        boolean[][] visited = new boolean[matrix.length][matrix[0].length];
        Queue<Node> queue = new LinkedList<>();
        queue.add(new Node(new int[]{0, 0}, 0));
        visited[0][0] = true;
        result.add(matrix[0][0]);

        while (!queue.isEmpty()) {
            Node cur = queue.poll();
            for (int i = 0; i <= 1; i++) {
                int nextDir = (cur.dir + i) % 4;
                int nextY = cur.pos[0] + dir[nextDir][0];
                int nextX = cur.pos[1] + dir[nextDir][1];
                if (nextY >= 0 && nextY < matrix.length && nextX >= 0 && nextX < matrix[0].length
                    && !visited[nextY][nextX]) {
                    queue.add(new Node(new int[]{nextY, nextX}, nextDir));
                    visited[nextY][nextX] = true;
                    result.add(matrix[nextY][nextX]);
                    break;
                }
            }
        }

        return result;
    }
}
