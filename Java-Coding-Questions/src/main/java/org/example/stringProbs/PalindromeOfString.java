package org.example.stringProbs;

public class PalindromeOfString {
    static boolean isPalindrome(String str, int start, int end){

        if(start>end)
            return true;
        if(str.charAt(start)!=str.charAt(end))
            return false;
        return isPalindrome(str,start+1, end-1);
    }
    public static void main(String[] args) {

        String str ="12321";
        System.out.println(isPalindrome(str, 0, str.length()-1));
        System.out.println("isPalindromeStr :: "+isPalindromeStr(str));
    }
    static boolean isPalindromeStr(String str){

        String temp = str;
        int start = 0;
        int end = str.length()-1;
        boolean flag=true;
        while(start<end){
            if(str.charAt(start)!=str.charAt(end)) {
                flag =false;
                break;
            }
            start++;
            end--;
        }
        return flag;
    }
}
