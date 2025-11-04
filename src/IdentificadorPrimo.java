import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class IdentificadorPrimo {

    JFrame frame = new JFrame("Identificador de Números Primos");
    JTextField inputField = new JTextField(15); 
    JButton checkButton = new JButton("Verificar Primalidade");
    JLabel resultLabel = new JLabel("Digite um número inteiro positivo.", SwingConstants.CENTER);
    
    JLabel explanationLabel = new JLabel(
        "<html><div style='text-align: center;'>" +
        "Um **número primo** é um inteiro positivo maior que 1 que é divisível " +
        "apenas por 1 e por ele mesmo." +
        "</div></html>", 
        SwingConstants.CENTER);

    Color backgroundColor = new Color(240, 240, 240); 
    Color buttonColor = new Color(70, 130, 180); 
    Color resultSuccessColor = new Color(34, 139, 34); 
    Color resultFailColor = new Color(178, 34, 34); 
    Font mainFont = new Font("Verdana", Font.PLAIN, 16);

    public IdentificadorPrimo() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(450, 300); 
        frame.setLayout(new BorderLayout(10, 10)); 
        frame.getContentPane().setBackground(backgroundColor);
        frame.setLocationRelativeTo(null); 

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS)); 
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        mainPanel.setBackground(backgroundColor);

        explanationLabel.setFont(new Font("Verdana", Font.ITALIC, 12));
        explanationLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        inputField.setFont(new Font("Verdana", Font.BOLD, 20));
        inputField.setHorizontalAlignment(JTextField.CENTER);
        inputField.setMaximumSize(new Dimension(300, 40)); 
        inputField.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        checkButton.setFont(mainFont);
        checkButton.setBackground(buttonColor);
        checkButton.setForeground(Color.WHITE);
        checkButton.setFocusable(false);
        checkButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        resultLabel.setFont(new Font("Verdana", Font.BOLD, 14));
        resultLabel.setForeground(Color.BLACK);
        resultLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        mainPanel.add(explanationLabel);
        mainPanel.add(Box.createVerticalStrut(15));
        
        JLabel inputTitle = new JLabel("Insira o número:", SwingConstants.CENTER);
        inputTitle.setFont(mainFont);
        inputTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(inputTitle);
        
        mainPanel.add(Box.createVerticalStrut(5)); 
        mainPanel.add(inputField);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(checkButton);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(resultLabel);

        frame.add(mainPanel, BorderLayout.CENTER);

        checkButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                checkPrimalidade();
            }
        });

        frame.setVisible(true);
    }

    private void checkPrimalidade() {
        String inputStr = inputField.getText().trim();
        resultLabel.setForeground(Color.BLACK);

        if (inputStr.isEmpty()) {
            resultLabel.setText("Erro: Por favor, insira um número.");
            return;
        }

        try {
            long numero = Long.parseLong(inputStr);

            if (numero < 1) {
                resultLabel.setText("Erro: O número deve ser um inteiro positivo (maior que 0).");
            } else if (numero > 10000000000L) {
                resultLabel.setText("Número muito grande. Limite de 10 bilhões.");
            } else {
                boolean isPrime = isPrimeNumber(numero);
                if (isPrime) {
                    resultLabel.setText(numero + " é um NÚMERO PRIMO! :)");
                    resultLabel.setForeground(resultSuccessColor);
                } else {
                    resultLabel.setText(numero + " NÃO é um número primo. :( ");
                    resultLabel.setForeground(resultFailColor);
                }
            }
        } catch (NumberFormatException ex) {
            resultLabel.setText("Erro: Entrada inválida. Digite apenas números inteiros.");
        }
    }

    private boolean isPrimeNumber(long n) {
        if (n <= 1) {
            return false;
        }
        if (n <= 3) {
            return true;
        }
        if (n % 2 == 0 || n % 3 == 0) {
            return false;
        }

        for (long i = 5; i * i <= n; i = i + 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(IdentificadorPrimo::new);
    }
}