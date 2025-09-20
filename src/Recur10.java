import java.util.Scanner;

public class Recur10 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        System.out.println(digitCount(n));
    }

    public static int digitCount(int n) {
        int i = 0;
        int sum=0;
        while (n>0) {
           sum+=n%10;
           n/=10;
           i++;
        }
        return sum;
    }
}
