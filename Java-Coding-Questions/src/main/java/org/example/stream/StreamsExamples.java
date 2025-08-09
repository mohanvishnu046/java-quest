package org.example.stream;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static java.util.Map.Entry;
public class StreamsExamples {
    public static void separateOddEven(){
        List<Integer> nums= List.of(4,12,34,65,1,15,17,14);
        List<Integer> evenList = nums.stream().collect(Collectors.partitioningBy(n->n%2==0)).get(true);

        System.out.println("Even : "+evenList);

        List<Integer> sortedList = nums.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        List<Integer> sortedListExact = nums.stream().sorted().collect(Collectors.toList());

        System.out.println("sortedList in reverse: "+sortedList);
        System.out.println("sortedListExact: "+sortedListExact);

        List<Integer> multipleOf5 = nums.stream()
                .filter(n->n%5==0)
                .collect(Collectors.toList());
        System.out.println("multipleOf5: "+multipleOf5);

    }
    public static void mergeArrays(){
        int[] a= {1,5,9,2,7,6};
        int[] b= {8,51,3,2,11,13};

        int [] mergedArray = IntStream.concat(Arrays.stream(a),Arrays.stream(b))
                .sorted().distinct().toArray();
        System.out.println("mergedArray : "+ Arrays.toString(mergedArray));

        int [] arrayMin3 = Arrays.stream(a).sorted().limit(3).toArray();
        System.out.println("arrayMin3 : "+ Arrays.toString(arrayMin3));

        int [] arrayMax3 = Arrays.stream(b)
                .boxed()
                .sorted(Comparator.reverseOrder())
                .limit(3)
                .mapToInt(Integer::intValue)
                .toArray();
        System.out.println("arrayMax3 : "+ Arrays.toString(arrayMax3));

    }
    public static void main(String[] args) {
//        separateOddEven();
//        FrequencyOfCharacter();
        mergeArrays();
    }
    public static void FrequencyOfCharacter(){

        String str="Mohan Vishnu chellanki";
        Map<Character,Long> frequencyCount = str.chars().mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        Optional<Entry<Character, Long>> second = frequencyCount.entrySet().stream()
                .sorted(Entry.comparingByValue(Comparator.reverseOrder()))
                        .skip(1).findFirst();

        int threshold =3;
        Map<Character, Long> foundCharacters = frequencyCount.entrySet().stream()
                .filter(entry->entry.getValue()>=threshold)
                .collect(Collectors.toMap(Entry::getKey, Entry::getValue));

        System.out.println("Even : "+frequencyCount);
        System.out.println("second : "+second);
        System.out.println("foundCharacters less than 2 : "+foundCharacters);
    }
}
