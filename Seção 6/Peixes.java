import java.util.Scanner;

public class Peixes {

    public static void main(String[] args){

            Scanner peso = new Scanner(System.in);

        System.out.print("Digite o peso de peixes: ");

        double p = peso.nextDouble(); // Peso de peixes

        System.out.printf("O peso de peixes é: %.2f kg%n", p);

        //int peso_exc = 50;
        double e; // Peso excedente
        double m; // Multa por quilo excedente

        if(p > 50 ){

            e = p - 50;

            System.out.printf("Houve um excedente de: %.2f kg%n", e);

            m = e * 4.00;
            
            System.out.printf("A multa pelo excesso de peso é: R$ %.2f%n", m);
        }

        peso.close();

    }
}