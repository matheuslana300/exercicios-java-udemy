import java.util.Scanner;

public class UsuarioSenha{
    public static void main(String[] args){
//                      ENTRADA
        Scanner scanner = new Scanner(System.in);
        String usuario;
        String senha;
        String resp;
//                      PROCESSAMENTO
        do {
            System.out.println("Digite um usuário: ");
            usuario = scanner.nextLine();

            System.out.println("Digite uma senha: ");
            senha = scanner.nextLine();

            if(senha.equals(usuario)){
                System.out.println("Usuário e senha são iguais.");
            }

            else{
                System.out.println("Dados cadastrados com sucesso.");
            }
        
            System.out.println("Deseja continuar? ");
            resp = scanner.nextLine();

        }while (resp.equalsIgnoreCase("Sim"));
//                         SAÍDA
        System.out.println("Sessão encerrada.");
        scanner.close();
    }
}
