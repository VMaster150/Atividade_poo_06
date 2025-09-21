import java.util.Scanner;
public class Q_28 {
    public static boolean dataValida(String data) {
        try {
            String[] partes = data.split("/");
            int d = Integer.parseInt(partes[0]);
            int m = Integer.parseInt(partes[1]);
            int a = Integer.parseInt(partes[2]);
            if (m < 1 || m > 12) return false;
            if (d < 1 || d > 31) return false;
            if ((m == 4 || m == 6 || m == 9 || m == 11) && d > 30) return false;
            if (m == 2) {
                boolean bissexto = (a % 4 == 0 && a % 100 != 0) || (a % 400 == 0);
                if (d > 29 || (d == 29 && !bissexto)) return false;
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String data = input.nextLine();
        System.out.println(dataValida(data));
    }
}
