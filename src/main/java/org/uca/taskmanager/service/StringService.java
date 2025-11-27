package org.uca.taskmanager.service;

import org.springframework.stereotype.Service;

@Service
public class StringService {
    public String StringReverse(String str) {
        StringBuilder result = new StringBuilder();
        for(int i = str.length() - 1; i >= 0; i--) {
            result.append(str.charAt(i));
        }
        return result.toString();
    }

    public String StringToUpper(String str) {
        return str.toUpperCase();
    }

    public int CountVowels(String str) {
        int count = 0;
        String vowels = "aeiouAEIOU";
        for(int i = 0; i < str.length(); i++) {
            if(vowels.indexOf(str.charAt(i)) >= 0) {
                count++;
            }
        }
        return count;
    }
}
