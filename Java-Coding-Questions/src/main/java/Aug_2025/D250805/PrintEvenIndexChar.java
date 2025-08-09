package Aug_2025.D250805;

public class PrintEvenIndexChar {
    public static void main(String[] args) {
        String str = "mohan vishnu chellanki";

        System.out.print("Even : ");
        for(int i=0;i<str.length();i++){
            if(i%2==0 && Character.isLetter(str.charAt(i)))
                System.out.print(str.charAt(i)+" ");
        }
        System.out.println();
        System.out.print("Odd : ");
        for(int i=0;i<str.length();i++){
            if(i%2!=0 && Character.isLetter(str.charAt(i)))
                System.out.print(str.charAt(i)+" ");
        }
    }
}
