import java.util.Scanner;

public class Recur9 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        System.out.println(ekub(a, b));
    }

    public static int ekub(int a, int b) {
        if (b == 0) return a;
        else return ekub(b, a % b);

    }
}
