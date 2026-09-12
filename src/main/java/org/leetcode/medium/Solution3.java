package org.leetcode.medium;


import java.util.*;

/**
 * [49. Group Anagrams] <a href="https://leetcode.com/problems/group-anagrams/description/">49</a>
 */
class Solution3 {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> result = new HashMap<>();

        for (String str : strs) {
            char[] charArray = str.toCharArray();
            Arrays.sort(charArray);
            String sortedWord = String.valueOf(charArray);
            result.computeIfAbsent(sortedWord, k -> new ArrayList<>()).add(str);
        }

        return new ArrayList<>(result.values());
    }
}
