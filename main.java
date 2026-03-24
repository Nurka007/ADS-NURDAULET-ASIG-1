import java.util.Scanner;
//1.
public class main{
    public static void printDigits(int n) {
        if (n == 0) {
            return;
        }
        printDigits(n / 10);
        System.out.println(n % 10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(0);
            printDigits(n);

    }
}
//2.import java.util.Scanner;
//
//public class main {
//    public static void readArray(int[] arr, int index, Scanner sc) {
//        if (index == arr.length) {
//            return;
//        }
//        arr[index] = sc.nextInt();
//        readArray(arr, index + 1, sc);
//    }
//
//    public static int sum(int[] arr, int n) {
//        if (n == 0) {
//            return 0;
//        }
//        return arr[n - 1] + sum(arr, n - 1);
//    }
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        int[] arr = new int[n];
//        readArray(arr, 0, sc);
//        int total = sum(arr, n);
//        double average = (double) total / n;
//        System.out.println(average);
//    }
//}
//3.import java.util.Scanner;
//
//public class main {
//    public static boolean isPrime(int n, int i) {
//        if (n <= 1) {
//            return false;
//        }
//        if (i == n) {
//            return true;
//        }
//        if (n % i == 0) {
//            return false;
//        }
//        return isPrime(n, i + 1);
//    }
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//
//        if (isPrime(n, 2)) {
//            System.out.println("Prime");
//        } else {
//            System.out.println("Composite");
//        }
//    }
//}
//4.import java.util.Scanner;
//
//public class main {
//    public static int factorial(int n) {
//        if (n == 0 || n == 1) {
//            return 1;
//        }
//        return n * factorial(n - 1);
//    }
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        System.out.println(factorial(n));
//    }
//}
//5.import java.util.Scanner;
//
//public class main {
//    public static int fibonacci(int n) {
//        if (n == 0) {
//            return 0;
//        }
//        if (n == 1) {
//            return 1;
//        }
//        return fibonacci(n - 1) + fibonacci(n - 2);
//    }
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        System.out.println(fibonacci(n));
//    }
//}
//6.import java.util.Scanner;
//
//public class main {
//    public static double power(double a, int n) {
//        if (n == 0) {
//            return 1;
//        }
//        if (n < 0) {
//            return 1 / power(a, -n);
//        }
//        return a * power(a, n - 1);
//    }
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        double a = sc.nextDouble();
//        int n = sc.nextInt();
//        System.out.println(power(a, n));
//    }
//}
//7.import java.util.Scanner;
//
//public class main {
//    public static void reverseRead(int n, Scanner sc) {
//        if (n == 0) {
//            return;
//        }
//        int x = sc.nextInt();
//        reverseRead(n - 1, sc);
//        System.out.print(x + " ");
//    }
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        reverseRead(n, sc);
//    }
//}
//8.import java.util.Scanner;
//
//public class main {
//    public static String allDigits(String s, int index) {
//        if (index == s.length()) {
//            return "Yes";
//        }
//        if (!Character.isDigit(s.charAt(index))) {
//            return "No";
//        }
//        return allDigits(s, index + 1);
//    }
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        String s = sc.nextLine();
//        System.out.println(allDigits(s, 0));
//    }
//}
//9.import java.util.Scanner;
//
//public class main {
//    public static int countChars(String s) {
//        if (s.equals("")) {
//            return 0;
//        }
//        return 1 + countChars(s.substring(1));
//    }
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        String s = sc.nextLine();
//        System.out.println(countChars(s));
//    }
//}
//10.public class main {
//    public static int gcd(int a, int b) {
//        if (b == 0) {
//            return a;
//        }
//        return gcd(b, a % b);
//    }
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int a = sc.nextInt();
//        int b = sc.nextInt();
//        System.out.println(gcd(a, b));
//    }
//}