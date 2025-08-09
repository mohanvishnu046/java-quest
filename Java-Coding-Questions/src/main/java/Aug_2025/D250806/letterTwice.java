package Aug_2025.D250806;

public class letterTwice {
    static void appendLetterCount(){ // using for loop
        String str1 = "aabbbccccee";
        StringBuilder sb2 = new StringBuilder();
        for(int i=0;i<str1.length();i++){
            int count =0;
            for(int j=i;j<str1.length();j++){
                if(str1.charAt(i)==str1.charAt(j)) {
                    count++;
                    if(j==str1.length()-1)
                        sb2.append(str1.charAt(i)).append(count);
                }
                else {
                    sb2.append(str1.charAt(i)).append(count++);
                    i=--j;
                    count=0;
                    break;
                }
            }
        }
        System.out.println("append letter count right after : "+sb2.toString());
    }

    static void letterCountAppend(){
        String str= "aabbbbcccddeee";
        StringBuilder sb = new StringBuilder();
        int count =1;
        for(int i=1;i<str.length();i++){
            if(str.charAt(i)==str.charAt(i-1))
                count++;
            else{
                sb.append(str.charAt(i-1)).append(count);
                count=1;
            }
        }
        sb.append(str.charAt(str.length()-1)).append(count);
        System.out.println("letterCount :: "+sb);
    }

    static void twiceLetter(){
        String str = "hello";
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<str.length();i++){
            sb.append(str.charAt(i)).append(str.charAt(i));
        }
        System.out.println("twiceLetter :: "+sb.toString());
    }
    public static void main(String[] args) {
        appendLetterCount(); // using for loop  a2b3c4e2e1
        twiceLetter();//    hheelllloo
        letterCountAppend();// efficient way    a2b4c3d2e3

    }
}
