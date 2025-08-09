package Aug_2025.D250801;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ReverseNum {
    final static Logger log= LoggerFactory.getLogger(ReverseNum.class);
    public static void main(String[] args) {
        int num = 237865;
        int dig,rev=0;
        while(num>0){
            dig = num%10;
            rev = rev*10+dig;
            num/=10;
        }
        log.info("reverse num :: "+rev);
    }
}
