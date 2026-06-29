package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main extends JFrame implements ActionListener {

    private final JTextField display;
    private double num1 = 0;
    private String operator = "";
    private boolean startNew = true;

    public Main() {
        setTitle("简易计算器");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());

        // 显示区域
        display = new JTextField("0");
        display.setFont(new Font("Consolas", Font.BOLD, 28));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setPreferredSize(new Dimension(280, 60));
        display.setBackground(Color.WHITE);
        display.setForeground(Color.BLACK);
        add(display, BorderLayout.NORTH);

        // 按钮区域 - 5 行 × 4 列
        JPanel buttonPanel = new JPanel(new GridLayout(5, 4, 4, 4));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        buttonPanel.setBackground(Color.DARK_GRAY);

        String[] buttonLabels = {
                "C",   "±",   "%",   "÷",
                "7",   "8",   "9",   "×",
                "4",   "5",   "6",   "−",
                "1",   "2",   "3",   "+",
                "0",   ".",   "=",   "√"
        };

        for (String label : buttonLabels) {
            JButton button = new JButton(label);
            button.setFont(new Font("Consolas", Font.BOLD, 20));
            button.addActionListener(this);

            boolean isFunc = isOperator(label) || label.equals("=") || label.equals("C")
                    || label.equals("±") || label.equals("%") || label.equals("√");
            if (isFunc) {
                button.setBackground(new Color(255, 159, 26));
                button.setForeground(Color.WHITE);
            } else {
                button.setBackground(new Color(80, 80, 80));
                button.setForeground(Color.WHITE);
            }
            button.setFocusPainted(false);
            buttonPanel.add(button);
        }

        add(buttonPanel, BorderLayout.CENTER);
        pack();
        setLocationRelativeTo(null);
    }

    private boolean isOperator(String s) {
        return s.equals("+") || s.equals("−") || s.equals("×") || s.equals("÷");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        switch (cmd) {
            case "C" -> {
                display.setText("0");
                num1 = 0;
                operator = "";
                startNew = true;
            }
            case "±" -> {
                double val = Double.parseDouble(display.getText());
                if (val != 0) {
                    display.setText(val < 0 ? String.valueOf(-val) : "-" + val);
                }
            }
            case "%" -> {
                double val = Double.parseDouble(display.getText());
                display.setText(String.valueOf(val / 100));
                startNew = true;
            }
            case "√" -> {
                double val = Double.parseDouble(display.getText());
                display.setText(val < 0 ? "错误" : String.valueOf(Math.sqrt(val)));
                startNew = true;
            }
            case "+", "−", "×", "÷" -> {
                num1 = Double.parseDouble(display.getText());
                operator = cmd;
                startNew = true;
            }
            case "=" -> {
                if (!operator.isEmpty()) {
                    double num2 = Double.parseDouble(display.getText());
                    double result = switch (operator) {
                        case "+" -> num1 + num2;
                        case "−" -> num1 - num2;
                        case "×" -> num1 * num2;
                        case "÷" -> num2 != 0 ? num1 / num2 : Double.NaN;
                        default -> num2;
                    };
                    if (Double.isNaN(result)) {
                        display.setText("错误");
                    } else {
                        display.setText(formatResult(result));
                    }
                    operator = "";
                    startNew = true;
                }
            }
            case "." -> {
                if (startNew) {
                    display.setText("0.");
                    startNew = false;
                } else if (!display.getText().contains(".")) {
                    display.setText(display.getText() + ".");
                }
            }
            default -> {
                // 数字键 0-9
                if (startNew) {
                    display.setText(cmd);
                    startNew = false;
                } else {
                    String current = display.getText();
                    if (current.equals("0")) {
                        display.setText(cmd);
                    } else {
                        display.setText(current + cmd);
                    }
                }
            }
        }
    }

    private String formatResult(double value) {
        if (value == (long) value) {
            return String.valueOf((long) value);
        }
        return String.valueOf(value);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
