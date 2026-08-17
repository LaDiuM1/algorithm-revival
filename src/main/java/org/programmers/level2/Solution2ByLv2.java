package org.programmers.level2;

/**
 * [카펫] <a href="https://school.programmers.co.kr/learn/courses/30/lessons/42842">42842</a>
 */
public class Solution2ByLv2 {

    public int[] solution(int brown, int yellow) {
        int total = brown + yellow;

        for(int i = 3; i < total; i++) {
            if(total % i == 0 && (total / i - 2) * (i - 2) == yellow) {
                return new int[]{Math.max(total / i, i), Math.min(total / i, i)};
            }
        }

        return null;
    }
}
