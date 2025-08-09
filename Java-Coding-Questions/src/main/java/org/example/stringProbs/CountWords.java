package org.example.stringProbs;

import java.util.Scanner;

public class CountWords {
    public static void main(String[] args) {
        try(Scanner scan= new Scanner(System.in)){
            String str= scan.nextLine();
            int count=1;
            for(int i=0;i<str.length()-1;i++){
                if((str.charAt(i)==' ') && (str.charAt(i+1)!=' '))
                    count++;
            }
            System.out.println("noOfWords: "+count);

            String[] splitStr=str.split("\\s+");
            System.out.println("noOfWords String array: "+splitStr.length);

            boolean isWord = false;
            int ct=0;
            for(int i=0;i<str.length();i++){
                char ch = str.charAt(i);
                if(Character.isWhitespace(ch))
                    isWord=false;
                else if (!isWord) {
                    ct++;
                    isWord = true;
                }
            }
            System.out.println("Words in String "+ct);
        }catch (Exception e){
            System.out.println(e);
        }
    }
}