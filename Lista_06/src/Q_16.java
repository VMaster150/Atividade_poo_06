import java.util.Scanner;

public class Q_16 {
    public static double celsiusParaFahrenheit(double c) {
        return (c * 9/5) + 32;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double c = input.nextDouble();
        System.out.println(celsiusParaFahrenheit(c));
    }
}
