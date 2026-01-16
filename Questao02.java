package ci.questao02;

// Bibliotecas utilizadas
import javax.swing.JOptionPane;

public class Questao02 {
    public static void main(String[] args) {

        try {
            // Obter o preço inputo do preço total
            String inputPreco = JOptionPane.showInputDialog("Qual é o preço (R$)?");
            int valor = Integer.parseInt(inputPreco);

            // Obter o input do percentual de desconto
            String inputPercentual = JOptionPane.showInputDialog("Qual é o percentual de desconto (%)?");
            float percentual = Float.parseFloat(inputPercentual);

            // Calculando o valor do desconto
            float valorDoDesconto = (valor * percentual) / 100;

            // Resultado final do desconto em dinheiro.
            JOptionPane.showMessageDialog(null, "O valor do desconto é: R$ " + valorDoDesconto);

        } catch (NumberFormatException e) {
            // Caso de exceção
            JOptionPane.showMessageDialog(null, "Por favor, digite apenas números válidos.");
        }
    }
}