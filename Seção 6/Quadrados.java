import java.util.Scanner;

public class Quadrados {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        float n1 = teclado.nextFloat();

        System.out.print("Digite o segundo número: ");
        float n2 = teclado.nextFloat();

        System.out.print("Digite o terceiro número: ");
        float n3 = teclado.nextFloat();

        System.out.print("Digite o quarto número: ");
        float n4 = teclado.nextFloat();

        float qn1 = n1 * n1;
        float qn2 = n2 * n2;
        float qn3 = n3 * n3;
        float qn4 = n4 * n4;

        if (qn3 > 1000) {
            System.out.println("Número 3: " + n3 + " Quadrado: " + qn3);
        } else {
            System.out.println("Números: " + n1 + ", " + n2 + ", " + n3 + ", " + n4);
            System.out.println("Quadrados: " + qn1 + ", " + qn2 + ", " + qn3 + ", " + qn4);
        }

        teclado.close();
    }
}