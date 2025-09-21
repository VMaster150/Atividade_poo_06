import java.util.Scanner;
public class Q_25 {
    public static boolean ehCapicua(int n) {
        String s = Integer.toString(n);
        String invertida = new StringBuilder(s).reverse().toString();
        return s.equals(invertida);
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        System.out.println(ehCapicua(n));
    }
}
