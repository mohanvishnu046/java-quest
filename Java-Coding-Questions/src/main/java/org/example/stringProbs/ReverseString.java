package org.example.stringProbs;

import java.util.Arrays;
import java.util.Collections;
import java.util.stream.Collectors;

public class ReverseString {
    static void reverseString(){
        String str="ReverseString";
        StringBuilder sb = new StringBuilder(str).reverse();
        System.out.println("StringBuilder: "+sb);

        StringBuilder sb1=new StringBuilder();
        for(int i=str.length()-1;i>=0;i--){
            sb1.append(str.charAt(i));
        }
        System.out.println("using loop: "+sb1);
    }

    public static void main(String[] args) {
        String st = "hello world";
        System.out.println("before "+st);

        String rev = st.chars()
                .mapToObj(c->(char)c)
                .collect(Collectors.collectingAndThen(Collectors.toList(), list ->{
                    Collections.reverse(list);
                    return list.stream()
                            .map(String::valueOf)
                            .collect(Collectors.joining());
                }));
        System.out.println("rev :: "+rev);


        String reverseStr = st.chars().mapToObj(c->(char)c)
                .collect(Collectors.collectingAndThen(
                        Collectors.toList(),list -> {
                            Collections.reverse(list);
                            return list.stream()
                                    .map(String::valueOf)
                                    .collect(Collectors.joining());
                        }
                ));
        System.out.println("After reverse: "+reverseStr);



    }

}
