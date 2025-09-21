import java.util.Scanner;
import java.util.Arrays;
public class Q_33 {
    public static boolean ehAnagramaAmor(String s) {
        char[] a = s.toLowerCase().toCharArray();
        char[] b = "amor".toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        return Arrays.equals(a, b);
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String s = input.nextLine();
        System.out.println(ehAnagramaAmor(s));
    }
}
