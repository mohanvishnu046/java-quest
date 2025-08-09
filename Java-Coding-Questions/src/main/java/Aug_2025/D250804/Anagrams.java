package Aug_2025.D250804;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Anagrams {

    static boolean isAnagram(String s1, String s2){
        s1= s1.replaceAll("\\s","").toLowerCase();
        s2= s2.replaceAll("\\s","").toLowerCase();

        if(s1.length()!=s2.length())
            return false;
        char[] charArray1 = s1.toCharArray();
        char[] charArray2 = s2.toCharArray();

        Arrays.sort(charArray1);
        Arrays.sort(charArray2);

        return Arrays.equals(charArray1,charArray2);
    }
    static boolean isAnagramStr(String s1, String s2){
        s1 = s1.replaceAll("\\s", "");
        s2 = s2.replaceAll("\\s", "");

        if(s1.length()!=s2.length())
            return false;
        int[] charCount = new int[256];

        for(int i=0;i<s1.length();i++){
            charCount[s1.charAt(i)]++;
            charCount[s2.charAt(i)]--;
        }
        for(int c: charCount){
            if(c!=0)
                return false;
        }
        return true;
    }
    static boolean isAnagramMap(String s1, String s2){
        s1 = s1.replaceAll("\\s", "");
        s2 = s2.replaceAll("\\s", "");

        if(s1.length()!=s2.length())
            return false;
        Map<Character,Integer> charCount = new HashMap<>();

        for(int i=0;i<s1.length();i++){
            charCount.put(s1.charAt(i), charCount.getOrDefault(s1.charAt(i),0)+1);
        }
        for(int i=0;i<s1.length();i++){
            if(!charCount.containsKey(s2.charAt(i)))
                return false;
            charCount.put(s2.charAt(i), charCount.get(s2.charAt(i))-1);
        }
        for (int count : charCount.values()) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }
    static boolean isAnagramStreams(String s1, String s2){
        s1 = s1.replaceAll("\\s", "");
        s2 = s2.replaceAll("\\s", "");

        if(s1.length()!=s2.length())
            return false;

        Map<Character,Long> s1CharCount = s1.chars()
                .mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        Map<Character,Long> s2CharCount = s2.chars()
                .mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        return s1CharCount.equals(s2CharCount);
    }

    static void countVowelConsonants(String s1){

        int vowel=0,consonants=0;

        for(int i=0;i<s1.length();i++){
            if("aeiouAEIOU".indexOf(s1.charAt(i))!=-1)
                vowel++;
            else if(Character.isLetter(s1.charAt(i)))consonants++;
        }
        System.out.println("vowel: "+vowel+" :: consonants :: "+consonants);
    }
    public static void main(String[] args) {
        String str1 = "silent";
        String str2 = "listen";
        System.out.println(isAnagram(str1,str2));
        System.out.println(isAnagramStr(str1,str2));
        System.out.println(isAnagramMap(str1,str2));
        System.out.println(isAnagramStreams(str1,str2));
        countVowelConsonants("mohan vishnu chellanki");
    }
}
