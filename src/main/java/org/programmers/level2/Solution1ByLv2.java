package org.programmers.level2;

import java.util.*;

/**
 * [소수 찾기] <a href="https://school.programmers.co.kr/learn/courses/30/lessons/42839">42839</a>
 */
public class Solution1ByLv2 {

    public int solution(String numbers) {
        HashSet<Integer> result = new HashSet<>();
        boolean[] visited = new boolean[numbers.length()];
        StringBuilder sb = new StringBuilder();

        dfs(numbers, visited, 0, sb, result);
        return result.size();
    }

    private void dfs(String str, boolean[] visited, int depth, StringBuilder sb, Set<Integer> result) {
        if(!sb.isEmpty()) {
            int number = Integer.parseInt(sb.toString());
            if(!result.contains(number)) {
                if(isPrime(number)) result.add(number);
            }
        }

        if(depth == str.length()) {
            return;
        }

        for(int i = 0; i < str.length(); i++) {
            if(!visited[i]) {
                visited[i] = true;
                sb.append(str.charAt(i));
                dfs(str, visited, depth + 1, sb, result);
                visited[i] = false;
                sb.deleteCharAt(sb.length() - 1);
            }
        }
    }

    private static boolean isPrime(int n) {
        if(n < 2) return false;
        for(int i = 2; i * i <= n; i++) {
            if(n % i == 0) return false;
        }
        return true;
    }
}
