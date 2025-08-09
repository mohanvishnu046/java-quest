package org.example.String16;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountCharOccurrence {
    private static void charOccurrence() {
        String str = "mohan vishnu chellanki";

        Map<Character,Long> occurrence = str.chars()
                .mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet().stream()
//                .filter(c->!c.getKey().equals(' '))
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1,e2)->e1,
                        LinkedHashMap::new
                ));

        System.out.println("Sorted character array :: "+occurrence);

        Optional<Map.Entry<Character, Long>> second = occurrence.entrySet().stream().skip(1).findFirst();
        System.out.println("second highest is "+second.get());
    }

    private static void wordsOccurrence(){
        String str = "mohan vishnu chellanki is wonderfull";
        int count=1;
        for(int i=0;i<str.length()-1;i++){
            if(str.charAt(i)==' ' && str.charAt(i+1)!=' ')
                count++;
        }
        System.out.println("noOfWords: "+count);

        Boolean isWord=false;
        int countWords=0;
        for(int i=0;i<str.length();i++){
            char c = str.charAt(i);
            if(Character.isWhitespace(c))
                isWord=false;
            else if(!isWord){
                isWord = true;
                countWords++;
            }
        }
        System.out.println("isWord len is "+countWords);
    }
    public static void main(String[] args) {
//        wordsOccurrence();
        charOccurrence();
    }
}
