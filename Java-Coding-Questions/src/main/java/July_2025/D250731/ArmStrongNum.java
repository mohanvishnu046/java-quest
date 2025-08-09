package July_2025.D250731;

public class ArmStrongNum {
    public static void main(String[] args) {
        int num= 4210818;//153,370,371,1634,92727,407,9926315,548834,4210818
        System.out.println("num "+num+" : "+isArmStrong(num));
    }
    static boolean isArmStrong(int num){
        int arm=0,temp=num,digit;
        int digits = String.valueOf(num).length();

        while(num>0){
            digit=num%10;
            arm+= (int) Math.pow(digit,digits);
            num /= 10;
        }
        if(temp==arm)
            return true;
        else return false;
    }
}
