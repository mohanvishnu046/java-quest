package org.example.stringProbs;

public class StringPalindrome {
    public static void main(String[] args) {
        String str="malayalam";
        String result = str +(isPalindrome(str,0,str.length()-1) ? " is palindrome":" is not a palindrome");
        System.out.println(result);
        palindromeWhile(21+str+12);
    }
    public static boolean isPalindrome(String str, int left, int right){

        if(left>=right)
            return true;
        if(str.charAt(left)!= str.charAt(right))
            return false;
        return isPalindrome(str, left+1, right-1);
    }
    public static void palindromeWhile(String string){
        boolean flag=true;
        int s=0;
        int e=string.length()-1;
        while(s<e){
            if(string.charAt(s)!=string.charAt(e)) {
                flag=false;
                break;
            }
            s++;
            e--;
        }
        if(flag)
            System.out.println(string+" is palindrome");
        else System.out.println(string+" is not a palindrome");
    }

    public void palindrome(){
        String str="malayalam";
        int len=str.length();
        boolean flag=true;
        for(int i=0;i<len/2;i++){
            if(str.charAt(i) != str.charAt(len-1-i)){
                flag=false;
                break;
            }
        }
        String result = flag? "palindrome":"not a palindrome";
        System.out.println(result);
    }
}
