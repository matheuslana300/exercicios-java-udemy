import java.util.Scanner;

public class ParImparSomaTotal{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);


        //                  ENTRADA

        int[] valores = new int [6];

        for (int i = 0; i < valores.length; i++){

            System.out.println("Digite o " + (i + 1) + "° número");

             valores[i] = scanner.nextInt();

        }

        //               PROCESSAMENTO

        int soma = 0;
        int qtdpar = 0;
        int qtdimpar = 0;

        for(int i = 0; i < valores.length; i++){

            if(valores[i] % 2 == 0){

                qtdpar = qtdpar + 1;
            
            }

            else{

                qtdimpar = qtdimpar + 1;

            }

            soma += valores[i];

        }

        //              SAÍDA

        System.out.println("Pares: " + somapar);
        System.out.println("Ímpares: " + somaimpar);
        System.out.println("Soma Total: " + soma);


        scanner.close();

    }     
}
