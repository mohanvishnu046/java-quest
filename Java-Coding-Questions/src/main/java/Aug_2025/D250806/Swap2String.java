package Aug_2025.D250806;

public class Swap2String {
    public static void main(String[] args) {
        String str1= "hello";
        String str2= "world";

        System.out.println(str1+" :: "+str2);

        str2 = str1+str2;

        str1 = str2.substring(str1.length());
        str2 = str2.substring(0,str2.length()-str1.length());

        System.out.println(str1+" :: "+str2);

    }
}
