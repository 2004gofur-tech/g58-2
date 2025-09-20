import java.util.Scanner;

public class Recur3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int x = in.nextInt();
        int n = 0;
        for (int i = 0; i < 3; i++) {
            n = in.nextInt();
            System.out.println(powerN(x,n));
        }
    }

    public static double powerN(int x, int n) {
        if (n == 0) return 1;
        if(n<0)return 1/powerN(x,-n);
        if (n % 2 == 1 && n > 0) return (int) (x * powerN(x, n - 1));
        if (n % 2 == 0 && n > 0) return (Math.pow(powerN(x,n/2),2));
        return 0;
    }
}
