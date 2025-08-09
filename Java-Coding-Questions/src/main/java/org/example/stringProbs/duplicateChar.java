package org.example.stringProbs;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class duplicateChar {
    public static void findDuplicates(String str){
        Map<Character,Integer> map=new HashMap<>();
        for(int i=0;i<str.length();i++){
          map.put(str.charAt(i), map.getOrDefault(str.charAt(i),0)+1);
        }
        System.out.println(map);// prints map
        map.forEach((key, value) -> System.out.print(key + ": " + value+" ")); //prints each value
        System.out.println();
        Iterator<Map.Entry<Character,Integer>> it= map.entrySet().iterator();
        while(it.hasNext()){//used to print duplicate character and occurrences
            Map.Entry<Character,Integer> entry=it.next();
            if(!entry.getValue().equals(1)) {
                System.out.print(entry.getKey() + ": " + entry.getValue());
                if(it.hasNext())
                    System.out.print(" ");
            }
        }
        System.out.println();
        //use set to print:
        Set<Character> set=map.keySet();
        int count=0;
        int size=set.size();
        for(char ch:set){
            count++;
            if(map.get(ch)>1) {
                System.out.print(ch + ": " + map.get(ch));
                if(count!=size) System.out.print(" ");
            }
        }
    }

    public static void main(String[] args) {
        findDuplicates("ababcdree");
    }
}
