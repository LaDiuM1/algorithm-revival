package org.programmers.level3;

import java.util.*;

/**
 * [정수 삼각형] <a href="https://school.programmers.co.kr/learn/courses/30/lessons/43105">43105</a>
 */
public class Solution3ByLv3 {

    public int solution(int[][] triangle) {
        for(int i = triangle.length - 2; i >= 0; i--) {
            for(int j = 0; j < triangle[i].length; j++) {
                triangle[i][j] += Math.max(triangle[i + 1][j], triangle[i + 1][j + 1]);
            }
        }

        return triangle[0][0];
    }
}
