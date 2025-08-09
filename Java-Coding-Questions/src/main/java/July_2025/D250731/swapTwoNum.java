package July_2025.D250731;

public class swapTwoNum {
    public static void main(String[] args) {
        int a=3,b=5;
        System.out.println("Before a: "+a+" b: "+b);
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("After a: "+a+" b: "+b);
    }
}
