import java.util.Scanner;

public class CalculadoraAposentadoria {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Recebe idade, sexo e anos de contribuição
        System.out.print("Digite a idade: ");
        int idade = scanner.nextInt();
        
        System.out.print("Digite o sexo (M para masculino, F para feminino): ");
        char sexo = scanner.next().charAt(0);
        
        System.out.print("Digite os anos de contribuição: ");
        int anosContribuicao = scanner.nextInt();
        
        // Regras simplificadas (baseadas em regras gerais brasileiras; ajuste conforme necessário)
        int idadeMinima = (sexo == 'M' || sexo == 'm') ? 65 : 62;
        int contribuicaoMinima = (sexo == 'M' || sexo == 'm') ? 35 : 30;
        
        // Verifica se pode se aposentar
        if (idade >= idadeMinima && anosContribuicao >= contribuicaoMinima) {
            System.out.println("Você já pode se aposentar!");
        } else {
            int anosFaltamIdade = Math.max(0, idadeMinima - idade);
            int anosFaltamContribuicao = Math.max(0, contribuicaoMinima - anosContribuicao);
            int anosFaltam = Math.max(anosFaltamIdade, anosFaltamContribuicao);
            System.out.printf("Faltam %d anos para se aposentar.%n", anosFaltam);
        }
        
        scanner.close();
    }
}