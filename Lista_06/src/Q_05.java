import java.util.Scanner;

public class Q_05 {
    public static String Q_05(String nome) {
        return "Olá, " + nome + "!";
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Digite seu nome: ");
        String nome = input.nextLine();
        System.out.println(Q_05(nome));
        input.close();
    }
}
