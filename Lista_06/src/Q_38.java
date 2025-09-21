import java.util.Scanner;
public class Q_38 {
    public static int segundoMaior(int[] v) {
        int maior = Integer.MIN_VALUE, segundo = Integer.MIN_VALUE;
        for (int x : v) {
            if (x > maior) {
                segundo = maior;
                maior = x;
            } else if (x > segundo && x != maior) {
                segundo = x;
            }
        }
        return segundo;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] v = new int[n];
        for (int i = 0; i < n; i++) v[i] = input.nextInt();
        System.out.println(segundoMaior(v));
    }
}
