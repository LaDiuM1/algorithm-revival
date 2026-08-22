package org.programmers.level3;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * [네트워크] <a href="https://school.programmers.co.kr/learn/courses/30/lessons/43162">43162</a>
 */
public class Solution1ByLv3 {

    public int solution(int n, int[][] computers) {
        boolean[] visited = new boolean[n];
        // 그래프 초기화
        List<List<Integer>> graph = new ArrayList<>();
        for(int i = 0; i < n; i++) {
            List<Integer> neighbors = new ArrayList<>();
            for(int j = 0; j < n; j++) {
                if(computers[i][j] == 1) neighbors.add(j);
            }
            graph.add(neighbors);
        }

        // bfs 탐색
        int countNetwork = 0;
        for(int start = 0; start < n; start++) {
            if(visited[start]) continue;
            countNetwork++;
            bfs(start, graph, visited);
        }

        return countNetwork;
    }

    private void bfs(int start, List<List<Integer>> graph, boolean[] visited) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(start);
        visited[start] = true;

        while(!queue.isEmpty()) {
            Integer cur = queue.poll();
            List<Integer> neighbors = graph.get(cur);
            for(Integer neighbor : neighbors) {
                if(visited[neighbor]) continue;
                visited[neighbor] = true;
                queue.add(neighbor);
            }
        }
    }

}
