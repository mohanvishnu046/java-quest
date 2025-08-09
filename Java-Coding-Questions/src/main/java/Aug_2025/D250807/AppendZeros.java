package Aug_2025.D250807;

public class AppendZeros {
    static void appendZerosEnd(String str){
        StringBuilder res = new StringBuilder();
        StringBuilder end = new StringBuilder();
        for(int i=0;i<str.length();i++){
            char c = str.charAt(i);
            if(Character.isDigit(c)) {
                if (c != '0') res.append(c);
                else if (c == '0') end.append(c);
            }
        }
        res.append(end);
        System.out.println(res);
    }

    static void appendZerosStart(String str){
        StringBuilder res = new StringBuilder();
        StringBuilder start = new StringBuilder();
        for(int i=0;i<str.length();i++){
            char c = str.charAt(i);
            if(Character.isDigit(c)) {
                if (c != '0') res.append(c);
                else if (c == '0') start.append(c);
            }
        }
        start.append(res);
        System.out.println(start);
    }

    public static void main(String[] args) {
        String str ="12034500678009";
        System.out.println(str);
        appendZerosEnd(str);
        appendZerosStart(str);
    }
}
