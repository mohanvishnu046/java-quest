package org.example.numaricques;

public class ArmstrongNum {

    public static boolean armstrongNum(int n){
        int value=n;
        int sum=0;
        int len=0;
        //find len of num;
        while(n!=0){
            len++;
            n/=10;
        }
        n=value;
        int pow= (int) (Math.log10(n)+1);//find len of num;

        while(n!=0){
            int temp=n%10;
            sum += (int)(Math.pow(temp,len));
            n/=10;
        }
        return sum==value;
    }
    public static void main(String[] args) {
        int n=9474;
        if(armstrongNum(n))
            System.out.println("Armstrong number");
        else System.out.println("Not Armstrong number");
    }
}
