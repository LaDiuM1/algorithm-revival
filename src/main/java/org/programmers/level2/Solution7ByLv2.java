package org.programmers.level2;

import java.util.Arrays;

/**
 * [가장 큰 수] <a href="https://school.programmers.co.kr/learn/courses/30/lessons/42746">42746</a>
 */
public class Solution7ByLv2 {

    public String solution(int[] numbers) {
        StringBuilder sb = new StringBuilder();

        Arrays.stream(numbers)
                .mapToObj(Integer::toString)
                .sorted((o1, o2) -> {
                    int combine1 = Integer.parseInt(o1 + o2);
                    int combine2 = Integer.parseInt(o2 + o1);

                    return Integer.compare(combine2, combine1);
                })
                .forEach(sb::append);

        while(sb.length() > 1 && sb.charAt(0) == '0') {
            sb.deleteCharAt(0);
        }

        return sb.toString();
    }

}
