package org.example.stringProbs;

// Reverse each word in a string;
public class RevsEachWord {
    public static String reverseWord(String str){

        StringBuilder sb=new StringBuilder();
        for(int i=str.length()-1;i>=0;i--)
            sb.append(str.charAt(i));
        return sb.toString();
    }

    public static void main(String[] args) {
        String str="mohan vishnu is mad man";
        System.out.println(str+" : "+str.length());
        String[] splitStr=str.trim().split(" ");
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<splitStr.length;i++){
            sb.append(reverseWord(splitStr[i]));
            if(i<splitStr.length-1)
                sb.append(" ");
        }
        System.out.println(sb+" : "+sb.length());
    }
}
