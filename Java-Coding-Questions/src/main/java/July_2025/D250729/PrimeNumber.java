package July_2025.D250729;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PrimeNumber {
    private static final Logger log = LoggerFactory.getLogger(PrimeNumber.class);

    static boolean isPrimeNum(int num){
        if(num<=1)
            return false;
        for(int i=2;i<=Math.sqrt(num);i++){
            if(num%i==0) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        int num=11;
        String result = isPrimeNum(num)? "its a prime number":"its not a prime number";
        log.info(result);
    }
}
