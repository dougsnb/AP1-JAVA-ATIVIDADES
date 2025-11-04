import java.util.Scanner;

public class CircuitoResistencias {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Recebe os valores das quatro resistências
        System.out.print("Digite o valor da resistência 1: ");
        double r1 = scanner.nextDouble();
        
        System.out.print("Digite o valor da resistência 2: ");
        double r2 = scanner.nextDouble();
        
        System.out.print("Digite o valor da resistência 3: ");
        double r3 = scanner.nextDouble();
        
        System.out.print("Digite o valor da resistência 4: ");
        double r4 = scanner.nextDouble();
        
        // Calcula a resistência equivalente em série (soma)
        double resistenciaEquivalente = r1 + r2 + r3 + r4;
        
        // Encontra a maior e a menor resistência
        double maior = Math.max(Math.max(r1, r2), Math.max(r3, r4));
        double menor = Math.min(Math.min(r1, r2), Math.min(r3, r4));
        
        // Exibe os resultados
        System.out.printf("Resistência equivalente: %.2f %n", resistenciaEquivalente);
        System.out.printf("Maior resistência: %.2f %n", maior);
        System.out.printf("Menor resistência: %.2f %n", menor);
        
        scanner.close();
    }
}