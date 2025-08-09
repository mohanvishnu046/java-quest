package org.example.stringProbs;

import java.util.ArrayList;
import java.util.List;

//find permutations of a string
public class permutations {

    static List<String> generatePermutations(String str){
        List<String> permutes = new ArrayList<>();
        permute(str.toCharArray(),0,permutes);
        return permutes;
    }
    static  void swap(char[] charArray,int i, int j){
        char temp = charArray[i];
        charArray[i]= charArray[j];
        charArray[j]= temp;
    }
    static void permute(char[] charArray, int index, List<String> permutes){
        if(index == charArray.length-1){
            permutes.add(String.valueOf(charArray));
        }
        for(int i=index;i<charArray.length;i++){
            swap(charArray,index,i);
            permute(charArray,index+1,permutes);
            swap(charArray,index,i);
        }
    }
     public static void main(String[] args) {
         String str = "abcdf";
         long startTime = System.nanoTime();
         List<String> list = generatePermutations(str);
         long endTime = System.nanoTime();
         long duration = endTime-startTime;
         System.out.println("permutations of "+str+" :: "+list.size()+" :: time "+duration+" nanoseconds :: "+list);
     }
}
