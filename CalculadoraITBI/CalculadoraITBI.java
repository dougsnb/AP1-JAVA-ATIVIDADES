import javax.swing.JOptionPane;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Locale;

public class CalculadoraITBI {
    public static void main(String[] args) {
        Locale brasil = Locale.of("pt", "BR");
        NumberFormat formatoMonetario = NumberFormat.getNumberInstance(brasil);

        double valorTransacao = 0;
        double valorVenal = 0;
        double porcentagemImposto = 0;

        try {
            // --- Recebe o valor de transação ---
            String transacaoStr = JOptionPane.showInputDialog("Digite o valor de transação do imóvel (Ex: 590.000,00):");
            valorTransacao = formatoMonetario.parse(transacaoStr).doubleValue();

            // --- Recebe o valor venal ---
            String venalStr = JOptionPane.showInputDialog("Digite o valor venal do imóvel (Ex: 350.000,00):");
            valorVenal = formatoMonetario.parse(venalStr).doubleValue();
            
            // --- Recebe a porcentagem do imposto ITBI ---
            String impostoStr = JOptionPane.showInputDialog("Digite a porcentagem do imposto ITBI (Ex: 3 para 3% ou 3,5):");
            // Se o usuário usar vírgula, o NumberFormat é mais seguro.
            porcentagemImposto = formatoMonetario.parse(impostoStr).doubleValue();
            
        } catch (ParseException e) {
            // Bloco de tratameo de erro se a conversão falhar
            JOptionPane.showMessageDialog(null, 
                "ERRO de Formato: Certifique-se de digitar números válidos no formato brasileiro (ponto para milhar e vírgula para decimal).", 
                "Erro de Entrada", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }

        // Determina o maior valor entre transação e venal
        double baseCalculo = Math.max(valorTransacao, valorVenal);

        // Calcula o imposto
        double imposto = baseCalculo * (porcentagemImposto / 100);

        // Formata o resultado para exibição (garante a formatação R$ em pt-BR)
        NumberFormat nfMoeda = NumberFormat.getCurrencyInstance(brasil);
        
        // Exibe o resultado
        JOptionPane.showMessageDialog(null, 
            "💸 **Cálculo de ITBI**\n\n" +
            "Valor base para cálculo: " + nfMoeda.format(baseCalculo) +
            "\nPorcentagem ITBI: " + formatoMonetario.format(porcentagemImposto) + "%" +
            "\n\n**Imposto ITBI a pagar:** " + nfMoeda.format(imposto),
            "Resultado da Calculadora ITBI", 
            JOptionPane.INFORMATION_MESSAGE);
    }
}