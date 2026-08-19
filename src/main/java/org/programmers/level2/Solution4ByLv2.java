package org.programmers.level2;

import java.util.*;

/**
 * [프로세스] <a href="https://school.programmers.co.kr/learn/courses/30/lessons/42587">42587</a>
 */
public class Solution4ByLv2 {

    public int solution(int[] priorities, int location) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((o1, o2) -> Integer.compare(o2, o1));
        Queue<int[]> q = new LinkedList<>();
        for(int i = 0; i < priorities.length; i++) {
            // index, priority
            q.add(new int[]{i, priorities[i]});
            pq.add(priorities[i]);
        }

        int count = 0;
        while(!q.isEmpty()) {
            int[] head = q.poll();
            int index = head[0];
            int priority = head[1];

            if(pq.peek() <= priority) {
                count++;
                if(index == location) {
                    return count;
                }
                pq.poll();
            } else {
                q.add(head);
            }
        }

        return count;
    }
}
