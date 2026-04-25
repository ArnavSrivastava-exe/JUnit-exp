import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * GUI Calculator Application
 * Modern, aesthetic calculator interface
 */
public class CalculatorGUI extends JFrame {
    
    private Calculator calculator;
    private JTextField display;
    private String currentInput = "";
    private String operator = "";
    private double firstOperand = 0;
    private boolean startNewNumber = true;
    
    public CalculatorGUI() {
        calculator = new Calculator();
        initializeUI();
    }
    
    private void initializeUI() {
        setTitle("Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        
        // Main panel with custom background
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(15, 15));
        mainPanel.setBackground(new Color(26, 26, 31));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Display
        display = new JTextField("0");
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setFont(new Font("SF Pro Display", Font.PLAIN, 48));
        display.setBackground(new Color(26, 26, 31));
        display.setForeground(Color.WHITE);
        display.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        display.setCaretColor(Color.WHITE);
        
        mainPanel.add(display, BorderLayout.NORTH);
        
        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 4, 10, 10));
        buttonPanel.setBackground(new Color(26, 26, 31));
        
        // Button definitions with colors
        String[][] buttonLabels = {
            {"AC", "±", "%", "÷"},
            {"7", "8", "9", "×"},
            {"4", "5", "6", "−"},
            {"1", "2", "3", "+"},
            {"0", ".", "√", "="}
        };
        
        for (String[] row : buttonLabels) {
            for (String label : row) {
                JButton button = createButton(label);
                buttonPanel.add(button);
            }
        }
        
        mainPanel.add(buttonPanel, BorderLayout.CENTER);
        
        add(mainPanel);
        pack();
        setLocationRelativeTo(null);
    }
    
    private JButton createButton(String label) {
        JButton button = new JButton(label);
        button.setFont(new Font("SF Pro Display", Font.PLAIN, 24));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(80, 80));
        
        // Color scheme
        if (label.equals("AC") || label.equals("±") || label.equals("%")) {
            // Function buttons - Light gray
            button.setBackground(new Color(165, 165, 165));
            button.setForeground(Color.BLACK);
        } else if (label.equals("÷") || label.equals("×") || label.equals("−") || 
                   label.equals("+") || label.equals("=") || label.equals("√")) {
            // Operator buttons - Orange/Accent
            button.setBackground(new Color(255, 159, 10));
            button.setForeground(Color.WHITE);
        } else {
            // Number buttons - Dark gray
            button.setBackground(new Color(58, 58, 60));
            button.setForeground(Color.WHITE);
        }
        
        // Special styling for 0 button
        if (label.equals("0")) {
            button.setPreferredSize(new Dimension(170, 80));
        }
        
        // Hover effects
        Color originalBg = button.getBackground();
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(originalBg.brighter());
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(originalBg);
            }
        });
        
        button.addActionListener(new ButtonClickListener());
        
        return button;
    }
    
    private class ButtonClickListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String command = ((JButton) e.getSource()).getText();
            
            switch (command) {
                case "AC":
                    clear();
                    break;
                case "±":
                    toggleSign();
                    break;
                case "%":
                    handlePercentage();
                    break;
                case "÷":
                case "×":
                case "−":
                case "+":
                    handleOperator(command);
                    break;
                case "=":
                    calculateResult();
                    break;
                case "√":
                    calculateSquareRoot();
                    break;
                case ".":
                    handleDecimal();
                    break;
                default:
                    handleNumber(command);
                    break;
            }
        }
    }
    
    private void clear() {
        currentInput = "";
        operator = "";
        firstOperand = 0;
        startNewNumber = true;
        display.setText("0");
    }
    
    private void toggleSign() {
        if (!display.getText().equals("0")) {
            double value = Double.parseDouble(display.getText());
            value = -value;
            display.setText(formatNumber(value));
            currentInput = display.getText();
        }
    }
    
    private void handlePercentage() {
        if (!display.getText().equals("0")) {
            double value = Double.parseDouble(display.getText());
            value = calculator.divide(value, 100);
            display.setText(formatNumber(value));
            currentInput = display.getText();
        }
    }
    
    private void handleOperator(String op) {
        if (!currentInput.isEmpty()) {
            if (!operator.isEmpty()) {
                calculateResult();
            } else {
                firstOperand = Double.parseDouble(display.getText());
            }
        }
        operator = op;
        startNewNumber = true;
    }
    
    private void calculateResult() {
        if (operator.isEmpty() || currentInput.isEmpty()) return;
        
        try {
            double secondOperand = Double.parseDouble(display.getText());
            double result = 0;
            
            switch (operator) {
                case "+":
                    result = calculator.add(firstOperand, secondOperand);
                    break;
                case "−":
                    result = calculator.subtract(firstOperand, secondOperand);
                    break;
                case "×":
                    result = calculator.multiply(firstOperand, secondOperand);
                    break;
                case "÷":
                    result = calculator.divide(firstOperand, secondOperand);
                    break;
            }
            
            display.setText(formatNumber(result));
            currentInput = display.getText();
            operator = "";
            startNewNumber = true;
            
        } catch (ArithmeticException ex) {
            display.setText("Error");
            currentInput = "";
            operator = "";
            startNewNumber = true;
        }
    }
    
    private void calculateSquareRoot() {
        try {
            double value = Double.parseDouble(display.getText());
            double result = calculator.sqrt(value);
            display.setText(formatNumber(result));
            currentInput = display.getText();
            startNewNumber = true;
        } catch (ArithmeticException ex) {
            display.setText("Error");
            currentInput = "";
            startNewNumber = true;
        }
    }
    
    private void handleDecimal() {
        if (startNewNumber) {
            currentInput = "0.";
            display.setText(currentInput);
            startNewNumber = false;
        } else if (!currentInput.contains(".")) {
            currentInput += ".";
            display.setText(currentInput);
        }
    }
    
    private void handleNumber(String num) {
        if (startNewNumber) {
            currentInput = num;
            startNewNumber = false;
        } else {
            currentInput += num;
        }
        display.setText(currentInput);
    }
    
    private String formatNumber(double number) {
        if (number == (long) number) {
            return String.format("%d", (long) number);
        } else {
            return String.format("%.8f", number).replaceAll("0*$", "").replaceAll("\\.$", "");
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            CalculatorGUI calc = new CalculatorGUI();
            calc.setVisible(true);
        });
    }
}
