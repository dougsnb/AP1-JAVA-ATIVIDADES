import javax.swing.JOptionPane;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Locale;

public class SistemaAvaliacao {
    public static void main(String[] args) {
        Locale brasil = Locale.of("pt", "BR"); 
        NumberFormat nf = NumberFormat.getNumberInstance(brasil);

        double prova1 = 0;
        double prova2 = 0;
        double trabalho = 0;
        
        try {
            // --- Recebe a nota da primeira prova ---
            String prova1Str = JOptionPane.showInputDialog("Digite a nota da primeira prova (Ex: 5,96):");
            // Usa o NumberFormat para converter, aceitando a vírgula decimal
            prova1 = nf.parse(prova1Str).doubleValue();
            
            // --- Recebe a nota da segunda prova ---
            String prova2Str = JOptionPane.showInputDialog("Digite a nota da segunda prova (Ex: 7,0):");
            prova2 = nf.parse(prova2Str).doubleValue();
            
            // --- Recebe a nota do trabalho ---
            String trabalhoStr = JOptionPane.showInputDialog("Digite a nota do trabalho (Ex: 8,5):");
            trabalho = nf.parse(trabalhoStr).doubleValue();
            
        } catch (ParseException e) {
            // Bloco de tratamento de erro: Captura se a conversão falhar.
            JOptionPane.showMessageDialog(null, 
                "⚠️ Erro de Entrada: Digite as notas usando o formato numérico brasileiro (vírgula).", 
                "Formato Inválido", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            return; // Encerra o programa
        }
        
        // Calcula a média (média simples das três notas)
        double media = (prova1 + prova2 + trabalho) / 3;
        
        // Determina se aprovado ou reprovado
        String status = (media >= 6) ? "Aprovado" : "Reprovado";
        
        // Formata a média para exibição (garante a vírgula na saída)
        nf.setMaximumFractionDigits(2);

        // Exibe a média e o status
        JOptionPane.showMessageDialog(null, 
            "🎓 **Resultado da Avaliação**\n\n" +
            "Média Final: " + nf.format(media) + // Usa o formato brasileiro
            "\nStatus: **" + status + "**",
            "Cálculo de Média",
            JOptionPane.INFORMATION_MESSAGE);
    }
}