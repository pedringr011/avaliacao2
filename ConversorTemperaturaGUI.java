import javax.swing.*;

public class ConversorTemperaturaGUI {
    public static void main(String[] args) {
        // Entrada: janela para o usuário digitar a temperatura
        String input = JOptionPane.showInputDialog(null,
                "Digite a temperatura em Celsius (°C):",
                "Conversor de Temperatura",
                JOptionPane.QUESTION_MESSAGE);

        // Verifica se o usuário clicou em Cancelar
        if (input == null) {
            JOptionPane.showMessageDialog(null, "Operação cancelada.");
            return;
        }

        try {
            // Converte a entrada para double
            double celsius = Double.parseDouble(input);

            // Cálculo das conversões
            double fahrenheit = (celsius * 9 / 5) + 32;
            double kelvin = celsius + 273.15;

            // Mensagem de saída
            String mensagem = String.format(
                    "Temperatura em Celsius: %.2f °C\n" +
                    "Temperatura em Fahrenheit: %.2f °F\n" +
                    "Temperatura em Kelvin: %.2f K",
                    celsius, fahrenheit, kelvin);

            // Exibição do resultado
            JOptionPane.showMessageDialog(null, mensagem,
                    "Resultado da Conversão", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                    "Entrada inválida. Por favor, insira um número válido.",
                    "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}
