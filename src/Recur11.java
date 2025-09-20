import java.util.Scanner;

public class Recur11 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = in.nextInt();
        }
        System.out.println(maxElem(n, a));

    }

    public static int maxElem(int n, int[] a) {
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if (a[i] > max) max = a[i];
        }
        return max;
    }
}
