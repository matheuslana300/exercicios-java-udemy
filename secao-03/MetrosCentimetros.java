import java.util.Scanner;

public class MetrosCentimetros {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o comprimento (em metros): ");
        float metros = scanner.nextFloat();

        float cm = metros * 100;

        System.out.println("Conversão: " + metros);
        System.out.println(metros + "m é igual a " + cm + "cm");

        scanner.close();
    }
}