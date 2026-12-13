import java.util.Scanner;

public class PesoMF {

    public static void main(String[] args){

        Scanner MF = new Scanner(System.in);

        System.out.print("Digite seu sexo (M/F): ");
        String sexo = MF.nextLine();

        System.out.print("Digite sua altura: ");
        float alt = MF.nextFloat();

        float peso_ideal = 0;

        if (sexo.equalsIgnoreCase("M")){
            peso_ideal = (72.7f * alt) - 58;
        }

        else if (sexo.equalsIgnoreCase("F")){
            peso_ideal = (62.1f * alt) - 44.7f;
        }
        System.out.println("Seu peso ideal é: " + peso_ideal);

        MF.close();

    }
}