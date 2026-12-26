import java.util.Scanner;
public class VetorSuperior {
    public static void main(String[] args){
        Scanner leitura = new Scanner(System.in);
        int[] vetor = new int [10];
        int[] maior = new int [10];
        int total = 0;
        
        for(int i = 0; i < vetor.length; i++){
            System.out.println("Digite um número: (" + (i + 1) + "/" + vetor.length + ")");
            vetor[i] = leitura.nextInt();
            if(vetor[i] > 50){
                maior[i] = vetor[i];
                total = total + 1;
            }
            
        }
        
        if(total == 0){
            System.out.println("Não há números existentes nessa condição.");
        }else{
            System.out.println("Maiores que 50: ");
            System.out.println("Posição\t\tNúmero");
            for(int i = 0; i < vetor.length; i++){
                if(maior[i] > 50){
                System.out.println((i + 1) + "\t\t" + maior[i]);
                }
            }
        }
        leitura.close();
    }
}