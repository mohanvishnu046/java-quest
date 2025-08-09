package Aug_2025.D250805;

import java.util.stream.Collectors;

public class RemoveSpace {
    public static void main(String[] args) {
        String str = "Java Programing Every Days 2 Questions";
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)!=' ')
                System.out.print(str.charAt(i));
        }
        System.out.println();
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)!=' ')
                sb.append(str.charAt(i));
        }
        System.out.println(sb+ " : using StringBuilder");

        String noSpace = str.chars().filter(c->c !=' ')
                .mapToObj(c->(char)c)
                .collect(Collectors.collectingAndThen(Collectors.toList(),l->
                        l.stream()
                                .map(String::valueOf)
                                .collect(Collectors.joining())));
        System.out.println(noSpace+ " : using Streams");

    }
}
