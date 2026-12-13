import java.util.Scanner;
public class IndicePoluicao{
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        System.out.print("Qual o índice de poluição? De 0.05 a 0.25: ");
        double indice = scanner.nextDouble();

        if(indice >= 0.5){
            System.out.print("Todas as indústrias deverão paralisar suas atividades!!");
        }
        
        else if(indice >= 0.4 && indice < 0.5){
            System.out.print("As indústrias dos grupos 1 e 2 deverão paralisar suas atividades!!");
        }

        else if(indice >= 0.3 && indice < 0.4){
            System.out.print("As indústrias do grupo 1 deverão paralisar suas atividades!!");
        }

        else if(indice >= 0.05 && indice <= 0.25){
            System.out.print("As atividades podem seguir normalmente!!");
        }        

        scanner.close();

    }

}