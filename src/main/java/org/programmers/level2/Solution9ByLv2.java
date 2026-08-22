package org.programmers.level2;

/**
 * [타겟 넘버] <a href="https://school.programmers.co.kr/learn/courses/30/lessons/43165">43165</a>
 */
public class Solution9ByLv2 {

    public int solution(int[] numbers, int target) {
        return dfs(numbers, 0, 0, target);
    }

    private int dfs(int[] numbers, int cur, int index, int target) {
        if(index == numbers.length) {
            return (cur == target) ? 1 : 0;
        }

        return dfs(numbers, cur + numbers[index], index + 1, target) +
               dfs(numbers, cur - numbers[index], index + 1, target);
    }

}
