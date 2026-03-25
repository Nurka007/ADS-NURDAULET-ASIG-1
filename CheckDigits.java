import java.util.Scanner;
public class CheckDigits {
    public static String allDigits(String s, int index) {
       if (index == s.length()) {
            return "Yes";
        }
       if (!Character.isDigit(s.charAt(index))) {
           return "No";
       }
        return allDigits(s, index + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(allDigits(s, 0));
    }
}
