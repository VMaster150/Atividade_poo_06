import java.util.Scanner;

public class Q_12 {
    public static String inverter(String s) {
        return new StringBuilder(s).reverse().toString();
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String s = input.nextLine();
        System.out.println(inverter(s));
    }
}
