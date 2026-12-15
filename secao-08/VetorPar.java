import java.util.Scanner;

public class VetorPar {
    public static void main(String[] args){

        //                  ENTRADA
        Scanner leitura = new Scanner(System.in);
        int[] vetor5 = new int [5];
        int[] vetorpar = new int[5];
        int num = 0;

        //                  PROCESSAMENTO
        for(num = 0; num < vetor5.length; num++){
            System.out.println("Digite um número: ");
            vetor5[num] = leitura.nextInt();

            if(vetor5[num] % 2 == 0){
                vetorpar[num] = vetor5[num];
            }
        }
        //                SAÍDA
        for (int i = 0; i < vetorpar.length; i++) {
            if(vetorpar[i] != 0){
                System.out.print(" " + vetorpar[i]);
            }
        }
        leitura.close();
    }
}
