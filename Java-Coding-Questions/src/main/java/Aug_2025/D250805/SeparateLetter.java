package Aug_2025.D250805;

public class SeparateLetter {
    public static void main(String[] args) {
        String str = "aABCbcDEdeFfGIKlo";
        StringBuilder sb1 = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        for(int i=0;i<str.length();i++){
            if(Character.isUpperCase(str.charAt(i))) sb1.append(str.charAt(i));
            else sb2.append(str.charAt(i));
        }
        System.out.println("UPPER :: "+sb1+" :: LOWER :: "+sb2); // UPPER :: ABCDEFGIK :: LOWER :: abcdeflo
    }
}
