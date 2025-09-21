import java.util.Scanner;

public class Q_03 {
    public static int Q_03(int a, int b) {
        return (a > b) ? a : b;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Digite o primeiro número: ");
        int a = input.nextInt();
        System.out.print("Digite o segundo número: ");
        int b = input.nextInt();
        System.out.println("Maior: " + Q_03(a, b));
        input.close();
    }
}
