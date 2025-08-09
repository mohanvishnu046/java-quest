package org.example.numaricques;

import java.util.Scanner;

public class fibonacciSeries {

    public static int fibonacci(int num ,int[] store){
        if(num<=1)
            return num;
        if(store[num]!=-1)
            return store[num];
        store[num]= fibonacci(num-1,store)+fibonacci(num-2,store);
        return store[num];
    }

    public static void main(String[] args) {
        try(Scanner scan=new Scanner(System.in)){
            int num=scan.nextInt();
            int store[] =new int[num];
            for(int i=0;i<num;i++){
                store[i]=-1;
            }
            for(int i=0;i<num;i++)
                System.out.print(fibonacci(i,store)+" ");
        }
    }
}
