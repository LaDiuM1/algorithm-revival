package org.programmers.level2;

import java.util.LinkedList;
import java.util.Queue;

/**
 * [게임 맵 최단거리] <a href="https://school.programmers.co.kr/learn/courses/30/lessons/1844">1844</a>
 */
public class Solution10ByLv2 {

    record Node(int y, int x, int distance) {}

    public int solution(int[][] maps) {
        int n = maps.length;
        int m = maps[0].length;
        int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        boolean[][] visited = new boolean[n][m];
        Queue<Node> queue = new LinkedList<>();
        queue.add(new Node(0, 0, 1));
        visited[0][0] = true;

        while(!queue.isEmpty()) {
            Node cur = queue.poll();
            for(int[] dir : dirs) {
                int nextY = cur.y + dir[0];
                int nextX = cur.x + dir[1];
                if(nextY < 0 || nextY >= n || nextX < 0 || nextX >= m) {
                    continue;
                }
                if(maps[nextY][nextX] == 1 && !visited[nextY][nextX]) {
                    if(nextY == n - 1 && nextX == m - 1) return cur.distance + 1;
                    visited[nextY][nextX] = true;
                    queue.add(new Node(nextY, nextX, cur.distance + 1));
                }
            }
        }

        return -1;
    }

}
