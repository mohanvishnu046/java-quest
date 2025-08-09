package org.example.numaricques;

import java.util.ArrayList;
import java.util.Scanner;
// Odd or Even and Prime nums in a list.
public class numbers {
    public static void findOddOrEven(int num){
        if(num%2==0)
            System.out.println(num+" even");
        else
            System.out.println(num+" odd");
    }
    public static boolean isfindPrimeOrNot(int num){
//        boolean flag=true;
        if(num>1){
        for(int i=2;i<=num/2;i++){
            if(num%i==0)
                return false;
        }
        return true;
        }else return false;
//        if(flag)
//            System.out.println(num+" prime");
//        else System.out.println(num+" not a prime");
    }
    public static void main(String[] args) {
        try(Scanner scan= new Scanner(System.in)){
            int num= scan.nextInt();
//            findOddOrEven(num);
//            in a range of num print all prime numbers
            ArrayList list=new ArrayList<>();
            for(int i=1;i<=num;i++) {
                if(isfindPrimeOrNot(i))
                    list.add(i);
            }
            System.out.println("list of prime number in range "+num+" :: "+list.size()+" :: "+list);
        }catch (Exception e){
            System.out.println(e);
        }
    }
}
