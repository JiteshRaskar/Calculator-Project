import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalculatorProject extends JFrame implements ActionListener {

    private JTextField display;
    private double num1 = 0, num2 = 0, result = 0;
    private String operator = "";
    private boolean operatorPressed = false;

    // iPhone-inspired color scheme
    private static final Color BACKGROUND_COLOR = new Color(0, 0, 0);
    private static final Color DISPLAY_COLOR = new Color(0, 0, 0);
    private static final Color NUMBER_BUTTON_COLOR = new Color(51, 51, 51);
    private static final Color OPERATOR_BUTTON_COLOR = new Color(255, 159, 10);
    private static final Color FUNCTION_BUTTON_COLOR = new Color(165, 165, 165);
    private static final Color TEXT_COLOR_WHITE = Color.WHITE;
    private static final Color TEXT_COLOR_BLACK = Color.BLACK;

    public CalculatorProject() {
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(320, 480);
        setLocationRelativeTo(null);
        setResizable(false);

        // Set background
        getContentPane().setBackground(BACKGROUND_COLOR);
        setLayout(new BorderLayout());

        // Create display
        createDisplay();

        // Create button panel
        createButtons();

        setVisible(true);
    }

    private void createDisplay() {
        display = new JTextField("0");
        display.setFont(new Font("Arial", Font.PLAIN, 32));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBackground(DISPLAY_COLOR);
        display.setForeground(TEXT_COLOR_WHITE);
        display.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        display.setPreferredSize(new Dimension(300, 120));
        display.setMargin(new Insets(10, 10, 10, 10));

        add(display, BorderLayout.NORTH);
    }

    private void createButtons() {
        JPanel buttonPanel = new JPanel(new GridBagLayout());
        buttonPanel.setBackground(BACKGROUND_COLOR);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[][] buttons = {
                {"AC", "±", "%", "÷"},
                {"7", "8", "9", "×"},
                {"4", "5", "6", "−"},
                {"1", "2", "3", "+"},
                {"0", ".", "="}
        };

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(5, 5, 5, 5);

        for (int row = 0; row < buttons.length; row++) {
            int colIndex = 0;
            for (String buttonText : buttons[row]) {
                JButton button = createStyledButton(buttonText);

                if (buttonText.equals("0")) {
                    gbc.gridx = colIndex;
                    gbc.gridy = row;
                    gbc.gridwidth = 2;
                    gbc.weightx = 2;
                    gbc.weighty = 1;
                    buttonPanel.add(button, gbc);
                    colIndex += 2;
                } else {
                    gbc.gridx = colIndex;
                    gbc.gridy = row;
                    gbc.gridwidth = 1;
                    gbc.weightx = 1;
                    gbc.weighty = 1;
                    buttonPanel.add(button, gbc);
                    colIndex++;
                }
            }
        }

        add(buttonPanel, BorderLayout.CENTER);
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 20));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(60, 60));
        button.addActionListener(this);

        if (isOperator(text) || text.equals("=")) {
            button.setBackground(OPERATOR_BUTTON_COLOR);
            button.setForeground(TEXT_COLOR_WHITE);
        } else if (isFunction(text)) {
            button.setBackground(FUNCTION_BUTTON_COLOR);
            button.setForeground(TEXT_COLOR_BLACK);
        } else {
            button.setBackground(NUMBER_BUTTON_COLOR);
            button.setForeground(TEXT_COLOR_WHITE);
        }

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(button.getBackground().brighter());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                if (isOperator(text) || text.equals("=")) {
                    button.setBackground(OPERATOR_BUTTON_COLOR);
                } else if (isFunction(text)) {
                    button.setBackground(FUNCTION_BUTTON_COLOR);
                } else {
                    button.setBackground(NUMBER_BUTTON_COLOR);
                }
            }
        });

        return button;
    }

    private boolean isOperator(String text) {
        return text.equals("+") || text.equals("−") || text.equals("×") || text.equals("÷");
    }

    private boolean isFunction(String text) {
        return text.equals("AC") || text.equals("±") || text.equals("%");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        try {
            if (command.matches("[0-9]")) {
                handleNumber(command);
            } else if (command.equals(".")) {
                handleDecimal();
            } else if (isOperator(command)) {
                handleOperator(command);
            } else if (command.equals("=")) {
                handleEquals();
            } else if (command.equals("AC")) {
                handleClear();
            } else if (command.equals("±")) {
                handlePlusMinus();
            } else if (command.equals("%")) {
                handlePercent();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            display.setText("Error");
        }
    }

    private void handleNumber(String num) {
        if (operatorPressed || display.getText().equals("0")) {
            display.setText(num);
            operatorPressed = false;
        } else {
            display.setText(display.getText() + num);
        }
    }

    private void handleDecimal() {
        if (operatorPressed) {
            display.setText("0.");
            operatorPressed = false;
        } else if (!display.getText().contains(".")) {
            display.setText(display.getText() + ".");
        }
    }

    private void handleOperator(String op) {
        if (!operator.isEmpty() && !operatorPressed) {
            handleEquals();
        }

        num1 = Double.parseDouble(display.getText());
        operator = op;
        operatorPressed = true;
    }

    private void handleEquals() {
        if (operator.isEmpty()) return;

        num2 = Double.parseDouble(display.getText());

        switch (operator) {
            case "+" -> result = num1 + num2;
            case "−" -> result = num1 - num2;
            case "×" -> result = num1 * num2;
            case "÷" -> {
                if (num2 != 0) {
                    result = num1 / num2;
                } else {
                    display.setText("Error");
                    return;
                }
            }
        }

        String resultText;

        if (result == Math.floor(result) && Math.abs(result) < 1e10) {
            resultText = String.valueOf((long) result);
        } else {
            result = Math.round(result * 1e8) / 1e8;
            resultText = String.valueOf(result);

            if (Math.abs(result) >= 1e10 || (Math.abs(result) < 1e-4 && result != 0)) {
                resultText = String.format("%.8e", result);
                resultText = resultText.replaceAll("0+$", "").replaceAll("\\.$", "");
            }
        }

        display.setText(resultText);
        operator = "";
        operatorPressed = true;
    }

    private void handleClear() {
        display.setText("0");
        num1 = 0;
        num2 = 0;
        result = 0;
        operator = "";
        operatorPressed = false;
    }

    private void handlePlusMinus() {
        double value = Double.parseDouble(display.getText());
        value = -value;

        if (value == Math.floor(value)) {
            display.setText(String.valueOf((long) value));
        } else {
            display.setText(String.valueOf(value));
        }
    }

    private void handlePercent() {
        double value = Double.parseDouble(display.getText());
        value = value / 100;
        display.setText(String.valueOf(value));
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | UnsupportedLookAndFeelException e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(CalculatorProject::new);
    }
}
