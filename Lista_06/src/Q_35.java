import java.util.Scanner;
public class Q_35 {
    public static String amOuPm(String hora) {
        String[] partes = hora.split(":");
        int h = Integer.parseInt(partes[0]);
        return (h < 12) ? "AM" : "PM";
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String hora = input.nextLine();
        System.out.println(amOuPm(hora));
    }
}
