package org.example.numaricques;

public class reverseNumber {

    public static int reverseNum(int n){
        int rev=0,temp;

        while(n!=0){
            temp=n%10;
            rev=rev*10+temp;
            n/=10;
        }
        System.out.println("reversed number : "+rev);
        return rev;
    }

    public static void main(String[] args) {
        int n=12321;
        System.out.println("Before reverse: "+n);
        if(n==reverseNum(n))
            System.out.println(n+" is palindrome");
        else System.out.println(n+" is not a palindrome");
    }
}
