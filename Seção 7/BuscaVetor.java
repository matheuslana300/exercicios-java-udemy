import java.util.Scanner;

public class BuscaVetor{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);


        //                  ENTRADA

        int[] valores = new int [8];

        for (int i = 0; i < valores.length; i++){

            System.out.println("Digite o " + (i + 1) + "° número");

             valores[i] = scanner.nextInt();

        }

        System.out.println("Digite um número que você quer encontrar: ");
        int buscado = scanner.nextInt();
        int contador = 0;

        //               PROCESSAMENTO

        for(int i = 0; i < valores.length; i++){

            if(valores[i] == buscado){

                contador = contador + 1;
            
            }

        }

        //              SAÍDA

        System.out.println("O valor buscado aparece " + soma + " vez(es)");

        scanner.close();

    }     
}
