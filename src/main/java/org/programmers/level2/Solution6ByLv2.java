package org.programmers.level2;

import java.util.*;

/**
 * [더 맵게] <a href="https://school.programmers.co.kr/learn/courses/30/lessons/42626">42626</a>
 */
public class Solution6ByLv2 {

    public int solution(int[] scoville, int K) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for(int score : scoville) {
            minHeap.add(score);
        }

        int count = 0;
        while(!minHeap.isEmpty() && minHeap.peek() < K) {
            if(minHeap.size() < 2) return -1;
            Integer minimum1 = minHeap.poll();
            Integer minimum2 = minHeap.poll();

            int mixed = minimum1 + (minimum2 * 2);
            minHeap.add(mixed);
            count++;
        }

        return count;
    }
}
