import java.util.Scanner;
public class Q_39 {
    public static int contarPalavras(String s) {
        String[] partes = s.trim().split("\\s+");
        return partes.length;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String s = input.nextLine();
        System.out.println(contarPalavras(s));
    }
}
