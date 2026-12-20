import java.util.Scanner;

public class SomaIndiceVetor {
    public static void main(String[] args){

        //                  ENTRADA
        Scanner leitura = new Scanner(System.in);
        int[] vetor1 = new int [10];
        int[] vetor2 = new int [10];
        int[] vetorsoma = new int [10];

        //                  PROCESSAMENTO
        for(int i = 0; i < vetor1.length; i++){
            System.out.println("Digite um número: (" + (i + 1) + "/" + vetor1.length + ")");
            vetor1[i] = leitura.nextInt();
        }

        for(int i = 0; i < vetor2.length; i++){
            System.out.println("Digite um número: (" + (i + 1) + "/" + vetor2.length + ")");
            vetor2[i] = leitura.nextInt();
        }

        for(int i = 0; i < vetorsoma.length; i++){
            vetorsoma[i] = vetor1[i] + vetor2[i];
        }

        //                SAÍDA
        /*System.out.println("Vetor 1:");
        for(int i = 0; i < vetor1.length; i++){
            System.out.println(vetor1[i]);
        }
       
        System.out.println("Vetor 2:");
        for(int i = 0; i < vetor2.length; i++){
            System.out.println(vetor2[i]);
        }*/

        System.out.println("Vetor Soma:");
        for(int i = 0; i < vetorsoma.length; i++){
            System.out.println(vetorsoma[i]);
        }

        leitura.close();
    }
}
