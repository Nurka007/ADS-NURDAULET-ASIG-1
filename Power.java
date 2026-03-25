import java.util.Scanner;

public class Power {
   public static double power(double a, int n) {
       if (n == 0) {
            return 1;
        }
        if (n < 0) {
            return 1 / power(a, -n);
        }
        return a * power(a, n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble();
        int n = sc.nextInt();
        System.out.println(power(a, n));
    }
}
