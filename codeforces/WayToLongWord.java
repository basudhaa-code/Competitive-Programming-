import java.util.*;

public WayToLongWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
      
        while (T != 0) {
            String word = sc.next();
            int len = word.length();
            if (len <= 10)
                System.out.println(word);
            else {
                StringBuffer sb = new StringBuffer();
                char ch = word.charAt(0);
                sb.append(ch);
                int newlen = len - 2;
                String str = String.valueOf(newlen);
                sb.append(str);
                ch = word.charAt(len - 1);
                sb.append(ch);
                System.out.println(sb);
            }
            T--;
        }
    }
}
