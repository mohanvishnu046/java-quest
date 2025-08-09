package Aug_2025.D250802;

public class SumOfDig {

    static int getDifSum(long num){
        long dig;
        int sum=0;
        while(num>0){
            dig = num%10;
            sum+=dig;
            num/=10;
        }
        return sum;
    }

    public static void main(String[] args) {
        long num = 123459880l;
        int digSum;
        boolean flag = true;
        while(flag){
            digSum = getDifSum(num);
            System.out.println("sum of digits "+num+" :: "+digSum);
            num = digSum;
            if(num>0&&num<=9)
                flag=false;
        }
    }
}
