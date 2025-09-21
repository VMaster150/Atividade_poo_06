import java.util.Scanner;
public class Q_29 {
    public static String converter(int segundos) {
        int h = segundos / 3600;
        int m = (segundos % 3600) / 60;
        int s = segundos % 60;
        return String.format("%02d:%02d:%02d", h, m, s);
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int segundos = input.nextInt();
        System.out.println(converter(segundos));
    }
}
