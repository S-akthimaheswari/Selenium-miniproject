import static java.lang.StringLatin1.charAt;

public class Main {
    public static void main(String[] args) {
        String str = "madam";
        String rev = "";
        for(int i=str.length()-1;i>=0;i--){
            rev = rev + charAt(i);
        }
        if(str.equals(rev)){
            System.out.println(str+ "is a palindrome");
        } else {
            System.out.println(str+ "is not a palindrome");
        }
    }
}