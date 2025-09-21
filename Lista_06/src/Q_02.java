import java.util.Scanner;

public class Q_02 {
    public static int Q_02(int n) {
        return n * 2;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int n = input.nextInt();
        System.out.println("Dobro: " + Q_02(n));
        input.close();
    }
}
