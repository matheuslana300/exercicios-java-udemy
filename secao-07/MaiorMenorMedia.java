import java.util.Scanner;

public class MaiorMenorMedia {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);


        //                  ENTRADA

        int[] valores = new int [10];

        for (int i = 0; i < valores.length; i++){

            System.out.println("Digite o " + (i + 1) + "° número");

             valores[i] = scanner.nextInt();

        }

        //               PROCESSAMENTO

        int maior = valores[0];
        int menor = valores[0];
        int soma = 0;

        for(int i = 0; i < valores.length; i++){

            if(valores[i] > maior){

                maior = valores[i];
            }

            if(valores[i] < menor){

                menor = valores[i];

            }

            soma += valores[i];

        }

        //              SAÍDA

        double media = (double) soma / valores.length;

        System.out.println("Maior número: " + maior);
        System.out.println("Menor número: " + menor);
        System.out.printf("Média: %.2f%n", media);


        scanner.close();

    }     
}
