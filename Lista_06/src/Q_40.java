import java.util.Scanner;
import java.util.ArrayList;
public class Q_40 {
    public static int[] apenasPrimos(int[] v) {
        ArrayList<Integer> lista = new ArrayList<>();
        for (int x : v) if (ePrimo(x)) lista.add(x);
        int[] res = new int[lista.size()];
        for (int i = 0; i < lista.size(); i++) res[i] = lista.get(i);
        return res;
    }
    public static boolean ePrimo(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] v = new int[n];
        for (int i = 0; i < n; i++) v[i] = input.nextInt();
        int[] res = apenasPrimos(v);
        for (int x : res) System.out.print(x + " ");
    }
}
