package org.example.numaricques;

public class factorial {

//  Recursion
    public static int doFactorial(int n){
        if(n==0)
            return 1;
        return n*doFactorial(n-1);
    }
    public static int doFactorialEffective(int n) {
        int result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }
    public static void main(String[] args) {
        System.out.println(doFactorialEffective(5));
    }
}
