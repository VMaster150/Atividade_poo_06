import java.util.Scanner;
public class Q_21 {
    public static boolean ehArmstrong(int n) {
        String s = Integer.toString(n);
        int qtd = s.length();
        int soma = 0;
        for (char c : s.toCharArray()) {
            int dig = c - '0';
            soma += Math.pow(dig, qtd);
        }
        return soma == n;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        System.out.println(ehArmstrong(n));
    }
}
