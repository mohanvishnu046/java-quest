package Aug_2025.D250807;

import java.util.stream.Collectors;

public class SeparateDateString {
    public static void main(String[] args) {
        String str = "su 3bbu123 Raju ";

        StringBuilder let= new StringBuilder();
        StringBuilder dig= new StringBuilder();
        for(int i=0;i<str.length();i++){
            char c = str.charAt(i);
            if(Character.isLetter(c))
                let.append(c);
            else if (Character.isDigit(c)) dig.append(c);
        }
        System.out.println("Let :: "+let+" :: Dig : "+dig);

        String letters = str.chars()
                .filter(Character::isLetter)
                .mapToObj(c->String.valueOf((char) c))
                .collect(Collectors.joining());

        String digits = str.chars()
                .filter(Character::isDigit)
                .mapToObj(c->String.valueOf((char)c))
                .collect(Collectors.joining());
        System.out.println("Letters :: "+letters+" :: Digits : "+digits);

    }
}
