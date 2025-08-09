package org.example.stream;

import java.util.*;
import java.util.function.Function;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import java.util.stream.IntStream;


public class StreamsWithString {

    private static final Logger log = Logger.getLogger(StreamsWithString.class.getName());
    public static void main(String[] args) {

        String str = "Hello World is good";

        System.out.println("sentence to reverse is "+str);

//
//        String result = Arrays.stream(str.split(" "))
//                        .map(w-> new StringBuilder(w).reverse().toString())
//                        .collect(Collectors.joining(" "));
//
//        System.out.println("world reverse sentence is "+result);
//
//        String finalResult = new StringBuilder(result).reverse().toString();
//
//        System.out.println("final reverse sentence is "+finalResult);
//
//        List<String> words = Arrays.asList(result.split(" "));
//
//        String sentReverse = IntStream.range(0,words.size())
//                .mapToObj(i-> words.get(words.size()-1-i))
//                .collect(Collectors.joining(" "));
//
//        System.out.println("sentReverse of a sentence is "+sentReverse);
//
//        Collections.reverse(words);
//        String finalResult_2 = String.join(" ", words);
//
//        System.out.println("final_2 reverse sentence is "+finalResult_2);

        Map<Character,Long> charCount = str.chars().mapToObj(c-> (char)c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println("sentence charCount is = "+charCount);

        Map<Character,Long> descendingOrder = charCount
                .entrySet()
                .stream()
                .filter(entry-> entry.getKey() != ' ')
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                        .collect(Collectors.toMap(
                                Map.Entry::getKey,
                                Map.Entry::getValue,
                                (e1,e2)->e1,
                                LinkedHashMap::new
                        ));

        System.out.println("descending order is "+descendingOrder);

        Optional<Map.Entry<Character, Long>> thirdChar = descendingOrder.entrySet()
                .stream()
                .skip(2)
                .findFirst();
        System.out.println("3rd highest character is = "+thirdChar);


    }

}
