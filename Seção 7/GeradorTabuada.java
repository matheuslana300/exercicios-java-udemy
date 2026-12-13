import java.util.Scanner;

public class GeradorTabuada{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("GERADOR DE TABUADA");

    //                  ENTRADA

        int[] tabuada = new int[10];

        System.out.println("Digite o número para realizar a tabuada: ");
        int num = scanner.nextInt();
        
    //               PROCESSAMENTO
        
        for(int i = 0; i < tabuada.length; i++){

            tabuada[i] = num * (i + 1);

        }

    //              SAÍDA
        
        System.out.println("Tabuada do número " + num + ": ");

        for(int i = 0; i < tabuada.length; i++){

            System.out.println(num + " x " + (i+1) + " = " + tabuada[i]);

        }    
        
        scanner.close();

    }
}
