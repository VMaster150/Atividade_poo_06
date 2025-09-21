import java.util.Scanner;
public class Q_22 {
    public static String decimalParaBinario(int n) {
        return Integer.toBinaryString(n);
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        System.out.println(decimalParaBinario(n));
    }
}
