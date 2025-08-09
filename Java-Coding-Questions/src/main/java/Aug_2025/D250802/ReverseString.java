package Aug_2025.D250802;


import java.util.Arrays;
import java.util.Collections;
import java.util.stream.Collectors;

public class ReverseString {
    static String reverseString(String str){//reverse String
        StringBuilder sb =new StringBuilder(str);
        return sb.reverse().toString();
    }
    public static void main(String[] args) {
        String str= "monkey whisper spread quick";

        String reverse =  str.chars().mapToObj(c->(char)c)
                .collect(Collectors.collectingAndThen(Collectors.toList(), list ->{
                    Collections.reverse(list);
                    return list.stream()
                            .map(String::valueOf)
                            .collect(Collectors.joining());
                }));
        System.out.println("2nd try reverse :: "+reverse);// output ::  kciuq daerps repsihw yeknom

        /* *****************************************************************************************************
        reverse words on sentence using for loop and stringBuilder
        ******************************************************************************************************* */

        String[] splitSentence = str.trim().split(" ");
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<splitSentence.length;i++){
            sb.append(reverseString(splitSentence[i]));
            if(i<splitSentence.length-1)
                sb.append(" ");
        }

        System.out.println("reverse words in sentence using for loop :: "+sb.toString());//yeknom repsihw daerps kciuq

        /* *****************************************************************************************************
        reverse words on sentence using streams
        ******************************************************************************************************* */

        String reverseString = Arrays.stream(str.trim().split(" "))
                .map(ReverseString::reverseString)
                .collect(Collectors.joining(" "));
        System.out.println("reverse words in sentence using Streams :: "+reverseString);
    }
}
