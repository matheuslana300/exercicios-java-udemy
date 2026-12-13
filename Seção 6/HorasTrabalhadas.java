import java.util.Scanner;

public class HorasTrabalhadas {

    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.print("Diigte o código do funcionário: ");
        int codigo = scanner.nextInt();

        System.out.print("Digite as horas trabalhadas: ");
        float horas = scanner.nextFloat();

        float salario;
        float e;
        float sal_exc;

        if (horas > 50f){

            e = horas - 50f;
            sal_exc = e * 20f;

        }

        else {

            e = 0f;
            sal_exc = 0f;
        }

        salario = horas * 10f;

        System.out.println("Código do funcionário: " + codigo);
        System.out.printf("Horas Trabalhadas: %.1f%n ", horas);
        System.out.printf("Horas Excedentes: %.1f%n ", e);
        System.out.printf("Salário: R$ %.2f%n", salario);
        System.out.printf("Salário Excedente: R$ %.2f%n ", sal_exc);

        scanner.close();
    }
}