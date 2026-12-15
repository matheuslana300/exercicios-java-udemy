import java.util.Scanner;

public class SuporteInformatica {
    public static void main(String[] args){

        //                  ENTRADA
        Scanner leitura = new Scanner(System.in);
        int totalmouses = 0;
        int ID;
        int resp;
        int condicao;
        int esfera = 0;
        int limpeza = 0;
        int cabo = 0;
        int quebrado = 0;

        //                  PROCESSAMENTO
        while(true){
            System.out.println("SUPORTE DE INFORMÁTICA");
            System.out.println(" ");
            System.out.println("Digite o nº de ID do mouse: ");
            ID = leitura.nextInt();
            System.out.println("ID Armazenado! " + ID);
            System.out.println(" ");
            totalmouses += 1;

            System.out.println("Selecione a condição do mouse:");
            System.out.println("1 - Necessita de esfera");
            System.out.println("2 - Necessita de limpeza");
            System.out.println("3 - Necessita troca do cabo ou conector");
            System.out.println("4 - Quebrado ou inutilizado");
            condicao = leitura.nextInt();

            switch(condicao){
                case 1: 
                    esfera +=1 ;
                break;

                case 2:
                    limpeza +=1 ;
                break;

                case 3:
                    cabo += 1;
                break;

                case 4:
                    quebrado += 1;
                break;

                default:
                    System.out.println("Condição não válida");
                break;
            }

            System.out.println("Deseja continuar?");
            System.out.println("Digite 1 para continuar");
            System.out.println("Digite 0 para finalizar");
            resp = leitura.nextInt();

            if (resp == 0){
                break;
            }
        }

        //                SAÍDA
        System.out.println("Quantidade de mouses: " + totalmouses);
        System.out.println("Situação                         Quantidade      Percentual");
        if(totalmouses > 0){
            double pctesfera = calcularPercentual(esfera, totalmouses);
            double pctlimpeza = calcularPercentual(limpeza, totalmouses);
            double pctcabo = calcularPercentual(cabo, totalmouses);
            double pctquebrado = calcularPercentual(quebrado, totalmouses);

            System.out.println("1 - Necessita de esfera:              " +  esfera + "           (" + pctesfera + "%)");
            System.out.println("2 - Necessita de limpeza:             " + limpeza + "           (" + pctlimpeza + "%)");
            System.out.println("3 - Necessita de cabo ou conector:    " + cabo + "           (" + pctcabo + "%)");
            System.out.println("4 - Quebrado ou inutilizado:          " + quebrado + "           (" + pctquebrado + "%)");
        }
        leitura.close();
    }

    public static double calcularPercentual(int quantidade, int total){
        if(total == 0){
            return 0.0;
        }
        return(quantidade * 100.0) / total;
    }
}
