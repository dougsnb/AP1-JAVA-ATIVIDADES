import java.util.Scanner;

public class CalculadoraDesconto {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Recebe o valor do produto
        System.out.print("Digite o valor do produto: ");
        double valorProduto = scanner.nextDouble();
        
        // Recebe a porcentagem de desconto (agora como string para lidar com "%")
        System.out.print("Digite a porcentagem de desconto (ex: 10 para 10%): ");
        String descontoInput = scanner.next();  // Lê como string
        double porcentagemDesconto;
        
        try {
            // Remove o "%" se presente e converte para double
            descontoInput = descontoInput.replace("%", "");
            porcentagemDesconto = Double.parseDouble(descontoInput);
        } catch (NumberFormatException e) {
            System.out.println("Erro: Porcentagem inválida. Use apenas números (ex: 35 ou 35%).");
            scanner.close();
            return;  // Sai do programa se a entrada for inválida
        }
        
        // Calcula o valor do desconto
        double valorDesconto = valorProduto * (porcentagemDesconto / 100);
        
        // Calcula o preço final
        double precoFinal = valorProduto - valorDesconto;
        
        // Exibe os resultados
        System.out.printf("Valor do desconto: R$ %.2f%n", valorDesconto);
        System.out.printf("Preço final do produto: R$ %.2f%n", precoFinal);
        
        scanner.close();
    }
}