package org.programmers.level2;

import java.util.*;

/**
 * [기능개발] <a href="https://school.programmers.co.kr/learn/courses/30/lessons/42586">42586</a>
 */
public class Solution3ByLv2 {

    private static class Feature {
        int progress;
        int speed;

        public Feature(int progress, int speed) {
            this.progress = progress;
            this.speed = speed;
        }
    }

    public int[] solution(int[] progresses, int[] speeds) {
        Queue<Feature> features = new LinkedList<>();

        for(int i = 0; i < progresses.length; i++) {
            features.add(new Feature(progresses[i], speeds[i]));
        }

        int[] result = new int[progresses.length];
        int curIndex = 0;
        for(int day = 1; !features.isEmpty(); day++) {
            boolean flag = false;
            while(!features.isEmpty() && features.peek().progress + (features.peek().speed * day) >= 100) {
                flag = true;
                features.poll();
                result[curIndex]++;
            }
            if(flag) curIndex++;
        }

        return Arrays.stream(result)
                .filter(i -> i != 0)
                .toArray();
    }
}
