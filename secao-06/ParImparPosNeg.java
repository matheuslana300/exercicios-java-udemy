import java.util.Scanner;

public class ParImparPosNeg {

    public static void main(String[] args){

      Scanner scanner = new Scanner (System.in);

      System.out.print("Digite um número: ");

      float numero = scanner.nextFloat();

      if (numero % 2 == 0) {
        System.out.println("Número par.");
      }
       else {
        System.out.println("Número ímpar.");
       }

       if (numero > 0) {
        System.out.println("Número positivo.");
      }
       else {
        System.out.println("Número negativo.");
       }

      scanner.close();

    }
}