import java.util.Scanner;
import java.util.ArrayList;
public class Q_27 {
    public static int[] interseccao(int[] v1, int[] v2) {
        ArrayList<Integer> lista = new ArrayList<>();
        for (int x : v1) {
            for (int y : v2) {
                if (x == y && !lista.contains(x)) lista.add(x);
            }
        }
        int[] res = new int[lista.size()];
        for (int i = 0; i < lista.size(); i++) res[i] = lista.get(i);
        return res;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n1 = input.nextInt();
        int[] v1 = new int[n1];
        for (int i = 0; i < n1; i++) v1[i] = input.nextInt();
        int n2 = input.nextInt();
        int[] v2 = new int[n2];
        for (int i = 0; i < n2; i++) v2[i] = input.nextInt();
        int[] res = interseccao(v1, v2);
        for (int x : res) System.out.print(x + " ");
    }
}
