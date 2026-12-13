import java.util.Scanner;

public class PesoIdeal {
    public static void main(String[] args) {
        Scanner pessoa = new Scanner(System.in);

        System.out.print("Digite sua altura, em m: ");
        float altura = pessoa.nextFloat();

        float pesoIdeal = (72.7f * altura) - 58f;
        System.out.println("Seu peso ideal é: " + pesoIdeal);

        pessoa.close();
    }
}