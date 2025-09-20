import java.util.Scanner;

public class Recur12 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String s = in.nextLine();
        System.out.println(digitCount(s));
    }

    public static int digitCount(String s) {
        return Character.isDigit(s.charAt(0)) ? 1 : +digitCount(s.substring(1));
    }
}
