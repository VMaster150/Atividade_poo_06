import java.util.Scanner;

public class Q_19 {
    public static int[] somaVetores(int[] v1, int[] v2) {
        int[] res = new int[v1.length];
        for (int i = 0; i < v1.length; i++) res[i] = v1[i] + v2[i];
        return res;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] v1 = new int[n], v2 = new int[n];
        for (int i = 0; i < n; i++) v1[i] = input.nextInt();
        for (int i = 0; i < n; i++) v2[i] = input.nextInt();
        int[] res = somaVetores(v1, v2);
        for (int x : res) System.out.print(x + " ");
    }
}
