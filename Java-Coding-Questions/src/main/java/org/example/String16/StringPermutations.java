package org.example.String16;

import java.util.ArrayList;
import java.util.List;

public class StringPermutations {
    public static void main(String[] args) {
        String str = "abc";
        List<String> permutations = generate(str);
        System.out.println("permutations in a list : "+permutations.size()+" :: "+permutations);
    }
    static List<String> generate(String str){
        List<String> output =new ArrayList<>();
        permutate(str.toCharArray(), 0,output);
        return output;
    }
    static void permutate(char[] charArray, int index,List<String> existingList){
        if(index==charArray.length-1){
            existingList.add(String.valueOf(charArray));
            return;
        }
        for(int i = index ;i < charArray.length;i++){
            swap(charArray,index,i);
            permutate(charArray,index+1,existingList);
            swap(charArray,index,i);
        }
    }
    static void swap(char[] charArray,int i,int j){
        char temp = charArray[i];
        charArray[i] = charArray[j];
        charArray[j] = temp;
    }

}
