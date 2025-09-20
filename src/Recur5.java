import java.util.Scanner;

public class Recur5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        for (int i = 1; i <= 3; i++) {
            int a = in.nextInt();
            System.out.println(fib2(a));
        }
    }

    public static int fib2(int n) {
        int[] m = new int[n];
        int i =2;
        m[0] = 1;
        m[1] = 1;
        while (i<n){
            m[i] = m[i - 1] + m[i - 2];
        }
       return m[i];
    }
}

