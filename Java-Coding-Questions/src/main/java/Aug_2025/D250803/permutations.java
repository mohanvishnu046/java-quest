package Aug_2025.D250803;

import java.util.ArrayList;
import java.util.List;

public class permutations {
    static void permute(char[] charArray, int index,List<String> permutes){
        if(charArray.length-1==index){
            permutes.add(String.valueOf(charArray));
            return;
        }
        for(int i=index;i<charArray.length;i++){
            swap(charArray,index,i);
            permute(charArray,index+1,permutes);
            swap(charArray, index, i);
        }
    }
    static void swap(char[] charArray,int i,int j){
         char temp = charArray[i];
         charArray[i] =charArray[j];
         charArray[j]= temp;
    }
    static List<String> generatePermutations(String str){
        List<String> permutes = new ArrayList<>();
        permute(str.toCharArray(),0,permutes);
        return permutes;
    }

    public static void main(String[] args) {
        String str = "abc";
        System.out.println("Permutations are "+generatePermutations(str));
    }
}
