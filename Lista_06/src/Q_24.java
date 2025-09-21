import java.util.Scanner;
public class Q_24 {
    public static int potencia(int base, int exp) {
        int resultado = 1;
        for (int i = 0; i < exp; i++) resultado *= base;
        return resultado;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int base = input.nextInt();
        int exp = input.nextInt();
        System.out.println(potencia(base, exp));
    }
}
