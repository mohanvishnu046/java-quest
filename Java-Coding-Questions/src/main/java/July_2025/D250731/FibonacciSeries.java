package July_2025.D250731;

import java.util.Scanner;

public class FibonacciSeries {
    public static void main(String[] args) {
        try(Scanner scan = new Scanner(System.in)){
            int num = scan.nextInt();
            int first = 0, second = 1, next;
            StringBuilder sb= new StringBuilder();

            for(int i=0;i<=num;i++){
                sb.append(first).append(" ");
                next =first+second;
                first=second;
                second= next;
            }
            System.out.println("Fibonacci Series :: "+sb);
        }
    }
}
