import java.util.Scanner;

public class Recur4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n= in.nextInt();
        for (int i = 1; i <= 3; i++) {
            int a= in.nextInt();
            System.out.println(fib1(a));
        }
       // System.out.println(fib1(n));
    }

    public static int fib1(int n) {
        int f1 = 1;
        int f2 = 1;
        for (int i = 3; i <= n; i++) {
            int t = f1 + f2;
            f1 = f2;
            f2 = t;
        }
        return f2;
    }
}
