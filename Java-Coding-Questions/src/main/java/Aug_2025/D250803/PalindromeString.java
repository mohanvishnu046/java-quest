package Aug_2025.D250803;

public class PalindromeString {
    static boolean palindrome_1(String str){
        String original = str;
        String reverse = new StringBuilder(str).reverse().toString();
        return reverse.equals(original);
    }
    static boolean palindrome_2(String str){
        int start=0,end=str.length()-1;
        boolean flag = true;
        while(start<end){
            if(str.charAt(start)!=str.charAt(end)) {
                flag = false;
            }
            start++;
            end--;
        }
        return flag;
    }

    public static void main(String[] args) {
        String str = "21malayalam12";

        System.out.println("Palindrome_1 "+str+" :: "+palindrome_1(str));
        System.out.println("Palindrome_2 "+str+" :: "+palindrome_2(str));
    }
}
