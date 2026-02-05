package calcGui;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class main extends JFrame {

    private JTextField display;
    private JRadioButton binMode, decMode;
    private double currentValue = 0;
    private double memoryValue = 0;
    private String operator = "";
    private boolean startNewNumber = true;

    public main() {
        setTitle("Java Calculator");
        setSize(650, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Menu Bar
        JMenuBar menuBar = new JMenuBar();
        menuBar.add(new JMenu("File"));
        menuBar.add(new JMenu("View"));
        menuBar.add(new JMenu("Additional"));
        menuBar.add(new JMenu("Constants"));
        menuBar.add(new JMenu("About"));
        menuBar.add(new JMenu("Source"));
        setJMenuBar(menuBar);

        // Display
        display = new JTextField("0");
        display.setFont(new Font("Arial", Font.PLAIN, 40));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        add(display, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // LEFT SIDE
        JPanel leftPanel = new JPanel(new BorderLayout(5, 5));

        // Mode Panel
        JPanel modePanel = new JPanel(new GridLayout(2, 1));
        modePanel.setBorder(BorderFactory.createTitledBorder("Mode"));

        binMode = new JRadioButton("Bin");
        decMode = new JRadioButton("Dec", true);

        ButtonGroup group = new ButtonGroup();
        group.add(binMode);
        group.add(decMode);

        binMode.addActionListener(e -> switchToBinary());
        decMode.addActionListener(e -> switchToDecimal());

        modePanel.add(binMode);
        modePanel.add(decMode);

        // Memory Panel
        JPanel memoryPanel = new JPanel(new GridLayout(4, 1, 5, 5));
        memoryPanel.setBorder(BorderFactory.createTitledBorder("Memory"));

        memoryPanel.add(createButton("MC", e -> memoryValue = 0));
        memoryPanel.add(createButton("MR", e -> {
            display.setText(String.valueOf(memoryValue));
            startNewNumber = true;
        }));
        memoryPanel.add(createButton("MS", e -> memoryValue = Double.parseDouble(display.getText())));
        memoryPanel.add(createButton("M+", e -> memoryValue += Double.parseDouble(display.getText())));

        // Trig Panel
        JPanel trigPanel = new JPanel(new GridLayout(6, 1, 5, 5));
        trigPanel.setBorder(BorderFactory.createTitledBorder("Trig / Const"));

        trigPanel.add(createButton("sin", e -> calculateTrig("sin")));
        trigPanel.add(createButton("cos", e -> calculateTrig("cos")));
        trigPanel.add(createButton("tan", e -> calculateTrig("tan")));
        trigPanel.add(createButton("π", e -> insertConstant(Math.PI)));
        trigPanel.add(createButton("e", e -> insertConstant(Math.E)));

        leftPanel.add(modePanel, BorderLayout.NORTH);
        leftPanel.add(memoryPanel, BorderLayout.CENTER);
        leftPanel.add(trigPanel, BorderLayout.SOUTH);

        // RIGHT SIDE
        JPanel rightPanel = new JPanel(new BorderLayout(5, 5));

        JPanel topButtons = new JPanel(new GridLayout(1, 3, 5, 5));
        topButtons.add(createButton("Back", e -> backspace()));
        topButtons.add(createButton("CE", e -> clearEntry()));
        topButtons.add(createButton("C", e -> clear()));

        JPanel grid = new JPanel(new GridLayout(5, 4, 5, 5));

        grid.add(createButton("7", e -> appendNumber("7")));
        grid.add(createButton("8", e -> appendNumber("8")));
        grid.add(createButton("9", e -> appendNumber("9")));
        grid.add(createButton("÷", e -> setOperator("/")));

        grid.add(createButton("4", e -> appendNumber("4")));
        grid.add(createButton("5", e -> appendNumber("5")));
        grid.add(createButton("6", e -> appendNumber("6")));
        grid.add(createButton("*", e -> setOperator("*")));

        grid.add(createButton("1", e -> appendNumber("1")));
        grid.add(createButton("2", e -> appendNumber("2")));
        grid.add(createButton("3", e -> appendNumber("3")));
        grid.add(createButton("-", e -> setOperator("-")));

        grid.add(createButton("0", e -> appendNumber("0")));
        grid.add(createButton(".", e -> appendDecimal()));
        grid.add(createButton("+/-", e -> toggleSign()));
        grid.add(createButton("+", e -> setOperator("+")));

        grid.add(createButton("√", e -> calculateSqrt()));
        grid.add(createButton("1/x", e -> calculateReciprocal()));
        grid.add(createButton("n!", e -> calculateFactorial()));
        grid.add(createButton("=", e -> calculate()));

        rightPanel.add(topButtons, BorderLayout.NORTH);
        rightPanel.add(grid, BorderLayout.CENTER);

        mainPanel.add(leftPanel, BorderLayout.WEST);
        mainPanel.add(rightPanel, BorderLayout.CENTER);

        add(mainPanel, BorderLayout.CENTER);

        JLabel label = new JLabel("Designed by Georgi Christov", JLabel.CENTER);
        label.setFont(new Font("Arial", Font.ITALIC, 12));
        add(label, BorderLayout.SOUTH);
    }

    // ===== LOGIC METHODS =====

    private JButton createButton(String text, ActionListener listener) {
        JButton b = new JButton(text);
        b.setFont(new Font("Arial", Font.PLAIN, 14));
        if (listener != null) b.addActionListener(listener);
        return b;
    }

    private void appendNumber(String num) {
        if (startNewNumber) {
            display.setText(num);
            startNewNumber = false;
        } else {
            display.setText(display.getText() + num);
        }
    }

    private void appendDecimal() {
        if (startNewNumber) {
            display.setText("0.");
            startNewNumber = false;
        } else if (!display.getText().contains(".")) {
            display.setText(display.getText() + ".");
        }
    }

    private void setOperator(String op) {
        currentValue = Double.parseDouble(display.getText());
        operator = op;
        startNewNumber = true;
    }

    private void calculate() {
        double value = Double.parseDouble(display.getText());
        double result;
        switch (operator) {
            case "+":
                result = currentValue + value;
                break;
            case "-":
                result = currentValue - value;
                break;
            case "*":
                result = currentValue * value;
                break;
            case "/":
                result = currentValue / value;
                break;
            default:
                result = value;
        }
        display.setText(String.valueOf(result));
        startNewNumber = true;
    }

    private void clear() {
        display.setText("0");
        currentValue = 0;
        operator = "";
        startNewNumber = true;
    }

    private void clearEntry() {
        display.setText("0");
        startNewNumber = true;
    }

    private void backspace() {
        String t = display.getText();
        display.setText(t.length() > 1 ? t.substring(0, t.length() - 1) : "0");
    }

    private void toggleSign() {
        display.setText(String.valueOf(-Double.parseDouble(display.getText())));
    }

    private void calculateSqrt() {
        display.setText(String.valueOf(Math.sqrt(Double.parseDouble(display.getText()))));
        startNewNumber = true;
    }

    private void calculateReciprocal() {
        display.setText(String.valueOf(1 / Double.parseDouble(display.getText())));
        startNewNumber = true;
    }

    private void calculateFactorial() {
        int n = Integer.parseInt(display.getText());
        long f = 1;
        for (int i = 2; i <= n; i++) f *= i;
        display.setText(String.valueOf(f));
        startNewNumber = true;
    }

    private void calculateTrig(String fn) {
        double r = Math.toRadians(Double.parseDouble(display.getText()));
        double res = 0;
        switch (fn) {
            case "sin":
                res = Math.sin(r);
                break;
            case "cos":
                res = Math.cos(r);
                break;
            case "tan":
                res = Math.tan(r);
                break;
        }
        display.setText(String.valueOf(res));
        startNewNumber = true;
    }

    private void insertConstant(double v) {
        display.setText(String.valueOf(v));
        startNewNumber = true;
    }

    private void switchToBinary() {
        int v = (int) Double.parseDouble(display.getText());
        display.setText(Integer.toBinaryString(v));
        startNewNumber = true;
    }

    private void switchToDecimal() {
        try {
            display.setText(String.valueOf(Integer.parseInt(display.getText(), 2)));
        } catch (Exception e) {
            display.setText("0");
        }
        startNewNumber = true;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            main calc = new main();
            calc.setVisible(true);
        });
    }
}