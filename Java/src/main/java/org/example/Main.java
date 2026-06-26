import java.util.*;
class Main {
    public static void main(String[] args) {
        String str = "sakthimaheswari";
        int count;
        boolean s;
        int i;
        for (i = 0; i < str.length(); i++) {
            count = 1;

            s = false;
            for (int k = 0; k < i; k++) {
                if (str.charAt(i) == str.charAt(k)) {
                    s = true;
                    break;
                }
            }

            if (s)
                continue;

            for (int j = i + 1; j < str.length(); j++) {
                if (str.charAt(i) == str.charAt(j)) {
                    count++;
                }
            }
            System.out.println(str.charAt(i) + " " + count);
        }
    }
}
