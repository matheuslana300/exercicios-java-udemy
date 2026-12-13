import java.util.Scanner;

public class MaiorNumero {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int resp;
        int num = 0;

        while (true) {

            System.out.print("Digite um número (Digite 0 para finalizar): ");
            resp = scanner.nextInt();
            
            if(resp > num){
                num = resp;
            }

            if(resp == 0){
                break;
            }

        }

        System.out.println("O maior número é: " + num);
        scanner.close();
    }     
}
