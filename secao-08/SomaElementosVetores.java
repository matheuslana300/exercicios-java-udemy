import java.util.Scanner;

public class SomaElementosVetores {
    public static void main(String[] args){

        //                  ENTRADA
        Scanner leitura = new Scanner(System.in);
        int[] vetor = new int [20];
        //int[] soma = new int [20];
        int total = 0;

        //                  PROCESSAMENTO
        for(int i = 0; i < vetor.length; i++){
            System.out.println("Digite um número: (" + (i + 1) + "/" + vetor.length + ")");
            vetor[i] = leitura.nextInt();
            total = total + vetor[i];
        }
        //                  SAÍDA
        System.out.println("Elementos: ");
        for(int i = 0; i < vetor.length; i++){
            System.out.print(vetor[i] + " ");
        }
        System.out.println("Soma Total: " + total);
        leitura.close();
    }
}
