import java.util.Scanner;
import java.util.ArrayList;
public class Q_26 {
    public static int[] removerRepetidos(int[] v) {
        ArrayList<Integer> lista = new ArrayList<>();
        for (int x : v) {
            if (!lista.contains(x)) lista.add(x);
        }
        int[] res = new int[lista.size()];
        for (int i = 0; i < lista.size(); i++) res[i] = lista.get(i);
        return res;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] v = new int[n];
        for (int i = 0; i < n; i++) v[i] = input.nextInt();
        int[] res = removerRepetidos(v);
        for (int x : res) System.out.print(x + " ");
    }
}
