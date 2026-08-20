package org.programmers.level2;

import java.util.*;

/**
 * [주식가격] <a href="https://school.programmers.co.kr/learn/courses/30/lessons/42584">42584</a>
 */
public class Solution5ByLv2 {

    public int[] solution(int[] prices) {
        int[] result = new int[prices.length];
        Stack<Integer> stack = new Stack<>();

        for(int i = 0; i < prices.length; i++) {
            while(!stack.isEmpty() && prices[stack.peek()] > prices[i]) {
                int stackIndex = stack.pop();
                result[stackIndex] = i - stackIndex;
            }
            stack.push(i);
        }

        while(!stack.isEmpty()) {
            int stackIndex = stack.pop();
            result[stackIndex] = prices.length - 1 - stackIndex;
        }

        return result;
    }
}
