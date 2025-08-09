package Aug_2025.D250801;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Scanner;

public class PalindromeDigits {
    final static Logger log = LoggerFactory.getLogger(PalindromeDigits.class);
    static boolean isPalindromeDig(int num){
        int original = num;
        int rev=0,dig;
        while(num>0){
            dig=num%10;
            rev=rev*10+dig;
            num/=10;
        }
        return rev == original;
    }

    public static void main(String[] args) {
        try(Scanner scan = new Scanner(System.in)) {

            while(true) {
                System.out.print("Enter num (Just enter to exit): ");
                String input = scan.nextLine();
                if(input.isEmpty())
                    break;
                try {
                    int num =Integer.parseInt(input);
                    log.info("is num palindrome : " + num + " :: " + isPalindromeDig(num));
                }catch (NumberFormatException e){
                    log.error("Input should be number  "+e);    
                }
            }
        }
    }
}
