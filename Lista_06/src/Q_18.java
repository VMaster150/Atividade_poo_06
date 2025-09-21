import java.util.Scanner;

import java.util.ArrayList;
public class Q_18 {
    public static int[] apenasPares(int[] v) {
        ArrayList<Integer> lista = new ArrayList<>();
        for (int x : v) if (x % 2 == 0) lista.add(x);
        int[] resultado = new int[lista.size()];
        for (int i = 0; i < lista.size(); i++) resultado[i] = lista.get(i);
        return resultado;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] v = new int[n];
        for (int i = 0; i < n; i++) v[i] = input.nextInt();
        int[] pares = apenasPares(v);
        for (int x : pares) System.out.print(x + " ");
    }
}
