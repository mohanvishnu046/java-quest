package Aug_2025.D250801;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CountDigits {
    private final static Logger log= LoggerFactory.getLogger(CountDigits.class);
    public static void main(String[] args) {
        int num = 23489;
        int count=0,div;
        while(num>0){
            div= num%10;
            num/=10;
            count++;
        }
        log.info("count of digits :: "+count);
    }
}
