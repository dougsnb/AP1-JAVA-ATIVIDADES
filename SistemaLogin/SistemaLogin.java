import java.util.Scanner;

public class SistemaLogin {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        final String LOGIN_CORRETO = "java8";
        final String SENHA_CORRETA = "java8";
        int tentativas = 3;
        
        while (tentativas > 0) {
            System.out.print("Digite o login: ");
            String login = scanner.nextLine();
            
            System.out.print("Digite a senha: ");
            String senha = scanner.nextLine();
            
            if (login.equals(LOGIN_CORRETO) && senha.equals(SENHA_CORRETA)) {
                System.out.println("Acesso concedido!");
                break;
            } else {
                tentativas--;
                if (tentativas > 0) {
                    System.out.printf("Login ou senha incorretos. Tentativas restantes: %d%n", tentativas);
                } else {
                    System.out.println("Acesso negado. Tentativas esgotadas.");
                }
            }
        }
        
        scanner.close();
    }
}