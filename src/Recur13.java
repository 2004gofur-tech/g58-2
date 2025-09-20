import java.util.Scanner;

public class Recur13 {
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        String s= in.nextLine();
        System.out.println(polindrom(s));
    }
    public static boolean polindrom(String s){
        if(s.length()<2)return true;
        if(s.charAt(0)==s.charAt(s.length()-1))return true;
   return false;
    }
}
