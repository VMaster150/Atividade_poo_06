import java.util.Scanner;
public class Q_23 {
    public static int contarVogais(String s) {
        s = s.toLowerCase();
        int cont = 0;
        for (char c : s.toCharArray()) {
            if ("aeiou".indexOf(c) != -1) cont++;
        }
        return cont;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String s = input.nextLine();
        System.out.println(contarVogais(s));
    }
}
