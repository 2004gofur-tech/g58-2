import java.util.Scanner;

public class Rekurt1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = 0;
        for (int i = 0; i < 3; i++) {
            a = in.nextInt();
            System.out.println(faktorial(a));
        }
    }

    public static int faktorial(int a) {
        if (a <= 1) return 1;
        return a * faktorial(a - 1);
    }
}
