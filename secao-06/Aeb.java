import java.util.Scanner;

public class Aeb {

    public static void main(String[] args){

      float a = 0;
      float b = 0;

      Scanner scanner = new Scanner (System.in);

      System.out.print("Digite um número: ");

      float numero = scanner.nextFloat();

      if (numero > 0) {
        a = numero;
      }
       else {
        b = numero;
       }

       System.out.println(a);
       System.out.println(b);
       
       scanner.close();

    }
}