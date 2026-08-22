package org.programmers.level2;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * [전화번호 목록] <a href="https://school.programmers.co.kr/learn/courses/30/lessons/42577">42577</a>
 */
public class Solution8ByLv2 {

    public boolean solution(String[] phone_book) {
        Set<String> phoneNums = new HashSet<>(Arrays.asList(phone_book));
        for(String phoneNum : phone_book) {
            phoneNums.remove(phoneNum);
            for(int i = 1; i <= phoneNum.length(); i++) {
                if(phoneNums.contains(phoneNum.substring(0, i))) {
                    return false;
                }
            }
            phoneNums.add(phoneNum);
        }

        return true;
    }

}
