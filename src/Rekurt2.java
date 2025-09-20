import java.util.Scanner;

public class Rekurt2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = 0;
        for (int i = 0; i < 3; i++) {
            n = in.nextInt();
            System.out.println(fact2(n));
        }
    }

    public static int fact2(int n) {
        if (n <= 1) return 1;
        return n * fact2(n - 2);
    }
}
