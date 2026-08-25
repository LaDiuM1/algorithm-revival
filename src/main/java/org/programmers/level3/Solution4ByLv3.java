package org.programmers.level3;

/**
 * [등굣길] <a href="https://school.programmers.co.kr/learn/courses/30/lessons/42898">42898</a>
 */
public class Solution4ByLv3 {
    public int solution(int m, int n, int[][] puddles) {
        int[][] dp = new int[n][m];
        dp[0][0] = 1;
        for (int[] puddle : puddles) {
            dp[puddle[1] - 1][puddle[0] - 1] = -1;
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (dp[i][j] == -1) {
                    dp[i][j] = 0;
                    continue;
                }
                if (i > 0) dp[i][j] += dp[i - 1][j];
                if (j > 0) dp[i][j] += dp[i][j - 1];
                dp[i][j] %= 1000000007;
            }
        }
        return dp[n - 1][m - 1] % 1000000007;
    }

    static void main() {
        new Solution4ByLv3().solution(5, 4, new int[][]{{2, 2}, {3, 1}});
    }
}
