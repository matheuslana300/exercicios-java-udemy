public class VetorOrdemInversa {
    public static void main(String[] args){

        //                  ENTRADA
        int[] vetor = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        //                  PROCESSAMENTO/SAÍDA
        for(int i = vetor.length - 1; i >= 0; i--){
            System.out.println(vetor[i]);
        }
    }
}
