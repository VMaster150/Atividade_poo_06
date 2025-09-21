import java.util.Scanner;
public class Q_34 {
    public static boolean quadradoPerfeito(int n) {
        int raiz = (int) Math.sqrt(n);
        return raiz * raiz == n;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        System.out.println(quadradoPerfeito(n));
    }
}
