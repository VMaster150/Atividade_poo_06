import java.util.Scanner;
public class Q_30 {
    public static String substituirEspacos(String s) {
        return s.replace(" ", "-");
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String s = input.nextLine();
        System.out.println(substituirEspacos(s));
    }
}
