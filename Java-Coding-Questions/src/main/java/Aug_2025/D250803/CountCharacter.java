package Aug_2025.D250803;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountCharacter {
    static Map<Character,Long> getCharacterCount(String str){
        return str.chars().mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()));
    }
    static Map<Character,Long> getSortedOccurrence(String str){
        return str.chars().mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet().stream()
                .filter(c->!c.getKey().equals(' '))
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1,e2)->e1,
                        LinkedHashMap::new));

    }

    static Character getSecondLead(String str){
        return str.chars().mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet().stream()
                .filter(c->!c.getKey().equals(' '))
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .skip(1)
                .findFirst().get().getKey();
    }
    private static Map<Character,Long> getDuplicates(String str) {
        return str.chars().mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet().stream()
                .filter(c->c.getValue()>1)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1,e2)->e1,
                        HashMap::new
                ));
    }

    private static Long getWordCount(String str) {
        return Arrays.stream(str.trim().split(" ")).filter(word->!word.isBlank())
                .count();
    }
    private static Long getWordCountByFor(String str){
        Long count =1l;
        for(int i=0;i<str.length()-1;i++){
            if(str.charAt(i)==' '&& str.charAt(i+1)!=' ')
                count++;
        }
        return count;
    }
static final Logger LOGGER = LoggerFactory.getLogger(CountCharacter.class);
    public static void main(String[] args) {
        String str ="monkey D luffy the rubber man";
        LOGGER.info("the character occurrence "+getCharacterCount(str));
        LOGGER.info("the character occurrence sorted "+getSortedOccurrence(str));
        LOGGER.info("2nd highest except \" \" "+getSecondLead(str));
        LOGGER.info("duplicates "+getDuplicates(str));
        LOGGER.info("count words with streams "+getWordCount(str));
        LOGGER.info("count words with for loop "+getWordCountByFor(str));
    }

}
