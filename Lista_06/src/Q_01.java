import java.util.Scanner;

public class Q_01 {
    public static boolean Q_01(int n) {
        return n % 2 == 0;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int n = input.nextInt();
        System.out.println("É par? " + Q_01(n));
        input.close();
    }
}
