import java.util.Scanner;
public class Q_32 {
    public static double media(int[] v) {
        int soma = 0;
        for (int x : v) soma += x;
        return (double) soma / v.length;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] v = new int[n];
        for (int i = 0; i < n; i++) v[i] = input.nextInt();
        System.out.println(media(v));
    }
}
