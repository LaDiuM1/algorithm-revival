package org.leetcode.easy;


import java.util.*;

/**
 * [724. Find Pivot Index] <a href="https://leetcode.com/problems/find-pivot-index/description/">724</a>
 */
class Solution2 {
    public int pivotIndex(int[] nums) {
        int left = 0;
        int right = Arrays.stream(nums).sum();

        for (int i = 0; i < nums.length; i++) {
            if(i > 0) left += nums[i - 1];
            right -= nums[i];
            if (left == right) return i;
        }

        return -1;
    }
}
