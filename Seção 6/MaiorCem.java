import java.util.Scanner;

public class MaiorCem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número: ");
        float numero = scanner.nextFloat();

        if (numero > 100) {
            System.out.println(numero);
        } else {
            System.out.println(0);
        }

        scanner.close();
    }
}