package org.example.stringProbs;

import java.util.HashMap;
import java.util.Map;

public class AnagramString {
    public static boolean isAnagram(String str1,String str2) {
        int len1=str1.length();
        int len2=str2.length();
        if(len2!=len1)
            return false;
        Map<Character,Integer> occurrence= new HashMap<>();
        for(char ch:str1.toCharArray())
            occurrence.put(ch,occurrence.getOrDefault(ch, 0)+1);
        for(char ch:str2.toCharArray())
            occurrence.put(ch,occurrence.getOrDefault(ch, 0)-1);
        for(int oc:occurrence.values())
            if(oc!=0)
                return false;
        return true;
    }

    public static boolean isAnagramEffective(String str1,String str2) {
        int len1=str1.length();
        int len2=str2.length();
        if(len2!=len1)
            return false;
        int[] frequency = new int[26];

        for(int i=0;i<len1;i++){
            frequency[str1.charAt(i)-'a']++;
            frequency[str2.charAt(i)-'a']--;
        }
        for(int i=0;i<len1;i++){
            if(frequency[i]!=0)
                return false;
        }
            return true;
    }

    public static void main(String[] args) {
        long startTime = System.nanoTime();
        if(isAnagramEffective("listen", "silent"))
//        if(isAnagram("listen", "silent"))
            System.out.println("Anagram");
        else System.out.println("Not an Anagram");
        long endTime = System.nanoTime();
        long duration = endTime - startTime;
        System.out.println("Time taken: " + (duration / 1_000_000.0) + " milliseconds");
    }
}
