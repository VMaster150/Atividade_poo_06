import java.util.Scanner;
public class Q_37 {
    public static int contarPrimos(int a, int b) {
        int cont = 0;
        for (int i = a; i <= b; i++) {
            if (ehPrimo(i)) cont++;
        }
        return cont;
    }
    public static boolean ehPrimo(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a = input.nextInt();
        int b = input.nextInt();
        System.out.println(contarPrimos(a, b));
    }
}
