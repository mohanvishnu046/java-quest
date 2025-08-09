package org.example.concepts;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class FindCharFrequency {
    public static void main(String[] args) {
        String str="aaabbcccc";
        Map<Character, Long> frequency = str.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c,
                        Collectors.counting()));
        System.out.println("Streams map: "+frequency);

        Map<Character, Integer> freq = new HashMap<>();
        for(int i=0;i<str.length();i++){
            char exist=str.charAt(i);
            freq.put(exist, freq.getOrDefault(exist, 0)+1);
        }
        System.out.println("Freq: "+freq);
    }
}
