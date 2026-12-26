import java.util.Scanner;
public class CodigoNumerico{
    public static void main(String[] args){
        Scanner leitura = new Scanner(System.in);
        double[] real = new double [5];
        int codigo;
        for(int i = 0; i < real.length; i++){
            System.out.println("Digite um valor: (" + (i+1) + "/" + real.length + ")");
            real[i] = leitura.nextDouble();
        }
        System.out.println("Digite um comando (código): ");
        System.out.println("Código 0: Finaliza o programa");
        System.out.println("Código 1: Mostra o vetor na ordem direta");
        System.out.println("Código 2: Mostra o vetor na ordem reversa");
        codigo = leitura.nextInt();

        switch(codigo){
            case 0:
                System.out.println("Finalizado.");
                break;

            case 1:
                for(int i = 0; i < real.length; i++){
                    System.out.println(real[i]);
                }
                break;

            case 2:
                for(int i = real.length - 1; i >= 0; i--){
                    System.out.println(real[i]);
                }
                break;

            default:
                System.out.println("Código Invalido");
                break;
        }
        leitura.close();
    }
}