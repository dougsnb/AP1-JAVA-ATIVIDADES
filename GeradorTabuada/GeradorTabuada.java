import java.util.Scanner;

public class GeradorTabuada {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Recebe o número
        System.out.print("Digite um número para gerar a tabuada: ");
        int numero = scanner.nextInt();
        
        // Gera e exibe a tabuada de 1 a 10
        System.out.println("Tabuada do " + numero + ":");
        for (int i = 1; i <= 10; i++) {
            System.out.printf("%d x %d = %d%n", numero, i, numero * i);
        }
        
        scanner.close();
    }
}
