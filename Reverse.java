import java.util.Scanner;
public class Reverse {
    public static void reverseRead(int n, Scanner sc) {
        if (n == 0) {
            return;
       }
        int x = sc.nextInt();
        reverseRead(n - 1, sc);
       System.out.print(x + " ");
   }

   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
        reverseRead(n, sc);
    }
}