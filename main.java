package calcGui;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class main extends JFrame {
    private JTextField display;
    private JRadioButton binMode, decMode;
    private double currentValue = 0;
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
        display = new JTextField("0", 10);
        display.setFont(new Font("Arial", Font.PLAIN, 40));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBackground(Color.WHITE);
        add(display, BorderLayout.NORTH);
        
        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Left Panel 
        JPanel leftPanel = new JPanel(new BorderLayout(5, 5));
        
        // Top panel 
        JPanel topLeftPanel = new JPanel(new GridLayout(1, 0, 5, 5));
        
        // Mode Panel
        JPanel modePanel = new JPanel(new BorderLayout());
        modePanel.setBorder(BorderFactory.createTitledBorder("Mode"));
        JPanel radioPanel = new JPanel(new GridLayout(2, 1));
        binMode = new JRadioButton("Bin");
        decMode = new JRadioButton("Dec", true);
        ButtonGroup modeGroup = new ButtonGroup();
        modeGroup.add(binMode);
        modeGroup.add(decMode);
        radioPanel.add(binMode);
        radioPanel.add(decMode);
        modePanel.add(radioPanel, BorderLayout.CENTER);
        
        // Memory Panel
        JPanel memoryPanel = new JPanel(new BorderLayout());
        memoryPanel.setBorder(BorderFactory.createTitledBorder("Memory"));
        JPanel memButtons = new JPanel(new GridLayout(7, 0, 5, 5));
        memButtons.add(createButton("", null));
        memButtons.add(createButton("MC", e -> {}));
        memButtons.add(createButton("MR", e -> {}));
        memButtons.add(createButton("MS", e -> {}));
        memButtons.add(createButton("M+", e -> {}));
        memoryPanel.add(memButtons, BorderLayout.CENTER);
        
        topLeftPanel.add(modePanel);
        topLeftPanel.add(memoryPanel);
        
        // TrigFncs Panel 
        JPanel trigPanel = new JPanel(new BorderLayout());
        trigPanel.setBorder(BorderFactory.createTitledBorder("TrigFncs"));
        JPanel trigButtons = new JPanel(new GridLayout(4, 0, 5, 5));
        trigButtons.add(createButton("sin(x)", e -> calculateTrig("sin")));
        trigButtons.add(createButton("cos(x)", e -> calculateTrig("cos")));
        trigButtons.add(createButton("tan(x)", e -> calculateTrig("tan")));
        trigButtons.add(createButton("cot(x)", e -> calculateTrig("cot")));
        trigPanel.add(trigButtons, BorderLayout.CENTER);
        
        leftPanel.add(topLeftPanel, BorderLayout.NORTH);
        leftPanel.add(trigPanel, BorderLayout.CENTER);
        
        // Right Panel 
        JPanel rightPanel = new JPanel(new BorderLayout(5, 5));
        
        // Top buttons 
        JPanel topButtons = new JPanel(new GridLayout(1, 3, 5, 5));
        topButtons.add(createButton("Backspace", e -> backspace()));
        topButtons.add(createButton("CE", e -> clearEntry()));
        topButtons.add(createButton("C", e -> clear()));
        
        // Number pad and operations
        JPanel buttonGrid = new JPanel(new GridLayout(4, 5, 5, 5));
        
        // Row 1
        buttonGrid.add(createButton("1", e -> appendNumber("1")));
        buttonGrid.add(createButton("2", e -> appendNumber("2")));
        buttonGrid.add(createButton("3", e -> appendNumber("3")));
        buttonGrid.add(createButton("√", e -> calculateSqrt()));
        buttonGrid.add(createButton("÷", e -> setOperator("/")));
        
        // Row 2
        buttonGrid.add(createButton("4", e -> appendNumber("4")));
        buttonGrid.add(createButton("5", e -> appendNumber("5")));
        buttonGrid.add(createButton("6", e -> appendNumber("6")));
        buttonGrid.add(createButton("log", e -> calculateLog()));
        buttonGrid.add(createButton("-", e -> setOperator("-")));
        
        // Row 3
        buttonGrid.add(createButton("7", e -> appendNumber("7")));
        buttonGrid.add(createButton("8", e -> appendNumber("8")));
        buttonGrid.add(createButton("9", e -> appendNumber("9")));
        buttonGrid.add(createButton("1/x", e -> calculateReciprocal()));
        buttonGrid.add(createButton("*", e -> setOperator("*")));
        
        // Row 4
        buttonGrid.add(createButton("+/-", e -> toggleSign()));
        buttonGrid.add(createButton("0", e -> appendNumber("0")));
        buttonGrid.add(createButton("n!", e -> calculateFactorial()));
        buttonGrid.add(createButton("=", e -> calculate()));
        buttonGrid.add(createButton("/", e -> setOperator("+")));
        
        rightPanel.add(topButtons, BorderLayout.NORTH);
        rightPanel.add(buttonGrid, BorderLayout.CENTER);
        
        mainPanel.add(leftPanel, BorderLayout.WEST);
        mainPanel.add(rightPanel, BorderLayout.CENTER);
        
        // Bottom label
        JLabel designLabel = new JLabel("Designed by Georgi Christov ( aka masterofpuppets )", JLabel.CENTER);
        designLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        
        add(mainPanel, BorderLayout.CENTER);
        add(designLabel, BorderLayout.SOUTH);
    }
    
    private JButton createButton(String text, ActionListener listener) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.PLAIN, 14));
        if (listener != null) {
            button.addActionListener(listener);
        }
        return button;
    }
    
    private void appendNumber(String num) {
        if (startNewNumber) {
            display.setText(num);
            startNewNumber = false;
        } else {
            display.setText(display.getText() + num);
        }
    }
    
    private void setOperator(String op) {
        currentValue = Double.parseDouble(display.getText());
        operator = op;
        startNewNumber = true;
    }
    
    private void calculate() {
        double displayValue = Double.parseDouble(display.getText());
        double result = 0;
        
        switch (operator) {
            case "+":
                result = currentValue + displayValue;
                break;
            case "-":
                result = currentValue - displayValue;
                break;
            case "*":
                result = currentValue * displayValue;
                break;
            case "/":
                result = currentValue / displayValue;
                break;
            default:
                result = displayValue;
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
        String text = display.getText();
        if (text.length() > 1) {
            display.setText(text.substring(0, text.length() - 1));
        } else {
            display.setText("0");
        }
    }
    
    private void toggleSign() {
        double value = Double.parseDouble(display.getText());
        display.setText(String.valueOf(-value));
    }
    
    private void calculateSqrt() {
        double value = Double.parseDouble(display.getText());
        display.setText(String.valueOf(Math.sqrt(value)));
        startNewNumber = true;
    }
    
    private void calculateLog() {
        double value = Double.parseDouble(display.getText());
        display.setText(String.valueOf(Math.log10(value)));
        startNewNumber = true;
    }
    
    private void calculateReciprocal() {
        double value = Double.parseDouble(display.getText());
        display.setText(String.valueOf(1.0 / value));
        startNewNumber = true;
    }
    
    private void calculateFactorial() {
        int value = Integer.parseInt(display.getText());
        long result = 1;
        for (int i = 2; i <= value; i++) {
            result *= i;
        }
        display.setText(String.valueOf(result));
        startNewNumber = true;
    }
    
    private void calculateTrig(String function) {
        double value = Double.parseDouble(display.getText());
        double radians = Math.toRadians(value);
        double result = 0;
        
        switch (function) {
            case "sin":
                result = Math.sin(radians);
                break;
            case "cos":
                result = Math.cos(radians);
                break;
            case "tan":
                result = Math.tan(radians);
                break;
            case "cot":
                result = 1.0 / Math.tan(radians);
                break;
        }
        
        display.setText(String.valueOf(result));
        startNewNumber = true;
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            main calc = new main();
            calc.setVisible(true);
        });
    }
}