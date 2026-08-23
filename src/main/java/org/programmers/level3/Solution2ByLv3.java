package org.programmers.level3;

import java.util.*;

/**
 * [단어 변환] <a href="https://school.programmers.co.kr/learn/courses/30/lessons/43163">43163</a>
 */
public class Solution2ByLv3 {

    record Node(String word, int count) {}

    public int solution(String begin, String target, String[] words) {
        Set<String> visited = new HashSet<>();
        Queue<Node> queue = new LinkedList<>();
        queue.add(new Node(begin, 0));
        visited.add(begin);

        if(!Arrays.asList(words).contains(target)) return 0;

        while(!queue.isEmpty()) {
            Node cur = queue.poll();
            // 단어 두 개를 비교해서 차이가 1인 것을 확인하고 큐에 넣어야함, 1 초과 시 바로 다음 word
            nextWord:
            for(String compWord : words) {
                int diff = 0;
                for(int i = 0; i < compWord.length(); i++) {
                    if(diff > 1) continue nextWord;
                    if(cur.word.charAt(i) != compWord.charAt(i)) {
                        diff++;
                    }
                }
                if(diff == 1 && !visited.contains(compWord)) {
                    if(target.equals(compWord)) return cur.count + 1;
                    visited.add(compWord);
                    queue.add(new Node(compWord, cur.count + 1));
                }
            }
        }

        return 0;
    }
}
