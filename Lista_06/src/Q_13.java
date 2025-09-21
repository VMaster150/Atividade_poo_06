import java.util.Scanner;

public class Q_13 {
    public static boolean ehPalindromo(String s) {
        String invertida = new StringBuilder(s).reverse().toString();
        return s.equalsIgnoreCase(invertida);
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String s = input.nextLine();
        System.out.println(ehPalindromo(s));
    }
}
