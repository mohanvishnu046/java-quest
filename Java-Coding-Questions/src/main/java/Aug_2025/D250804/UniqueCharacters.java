package Aug_2025.D250804;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class UniqueCharacters {
    static void getUnique(String str){
        boolean[] unique =new boolean[127];
        for(int i=0;i<str.length();i++){
            char c = str.charAt(i);
            if(!unique[c]&&Character.isLetter(c)) {//to check only characters.
//            if(!unique[c]) {//include space " "
                unique[c] = true;
                System.out.print(c + " ");
            }
        }
    }
    static void uniqueChar(String str){

        List<Character> uniqueChar = str.chars()
                .mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet().stream()
//                .filter(e-> e.getValue()  == 1)//get characters are appears once.
                .filter(e-> !(e.getKey()  == ' '))// filter space " "
                .map(Map.Entry::getKey)//get only keys from map.
                .collect(Collectors.toList());
        System.out.println();
        for(char c:uniqueChar){
            System.out.print(c+" ");
        }
//        System.out.println(uniqueChar);
    }


    public static void main(String[] args) {
        getUnique("mohan vishnu chellanki");
        uniqueChar("mohan vishnu chellanki");
    }
}
