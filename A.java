import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.DecimalFormat;

public class Calculator extends JFrame implements ActionListener {

    private JLabel display;
    private String current = "0";
    private double previous = 0;
    private String operator = "";
    private boolean enteringSecond = false;

    Color bg = new Color(25, 25, 25);
    Color num = new Color(64, 64, 64);
    Color top = new Color(210, 210, 210);
    Color op = new Color(255, 153, 0);
    Color border = new Color(40, 40, 40);

    DecimalFormat fmt = new DecimalFormat("###########.##########");

    public Calculator() {

        setTitle("Calculator");
        setSize(320, 520);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBackground(bg);
        main.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        setContentPane(main);

        display = new JLabel("0", SwingConstants.RIGHT);
        display.setOpaque(true);
        display.setBackground(bg);
        display.setForeground(Color.WHITE);
        display.setFont(new Font("Segoe UI", Font.PLAIN, 42));
        display.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        main.add(display, BorderLayout.NORTH);

        JPanel p = new JPanel(new GridLayout(5, 4, 6, 6));
        p.setBackground(bg);

        String[] btns = {
            "AC", "+/-", "%", "÷",
            "7", "8", "9", "×",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "0", ".", "√", "="
        };

        for (String t : btns) p.add(createButton(t));

        main.add(p, BorderLayout.CENTER);
    }

    private JButton createButton(String t) {
        JButton b = new JButton(t);
        b.setFocusPainted(false);
        b.setFont(new Font("Segoe UI", Font.BOLD, 22));
        b.setBorder(BorderFactory.createMatteBorder(1, 1, 1, 1, border));

        if ("AC +/- %".contains(t)) {
            b.setBackground(top);
            b.setForeground(Color.BLACK);
        } else if ("÷ × - + =".contains(t)) {
            b.setBackground(op);
            b.setForeground(Color.WHITE);
        } else {
            b.setBackground(num);
            b.setForeground(Color.WHITE);
        }

        b.addActionListener(this);
        return b;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = ((JButton) e.getSource()).getText();

        if (cmd.matches("[0-9]")) number(cmd);
        else if (cmd.equals(".")) dot();
        else if (cmd.equals("AC")) clear();
        else if (cmd.equals("+/-")) sign();
        else if (cmd.equals("%")) percent();
        else if (cmd.equals("√")) root();
        else if ("÷ × - +".contains(cmd)) setOperator(cmd);
        else if (cmd.equals("=")) calculate();

        updateDisplay();
    }

    private void number(String n) {
        if (!enteringSecond) {
            current = n;
            enteringSecond = true;
        } else {
            current += n;
        }
    }

    private void dot() {
        if (!current.contains(".")) current += ".";
    }

    private void clear() {
        current = "0";
        previous = 0;
        operator = "";
        enteringSecond = false;
    }

    private void sign() {
        if (current.startsWith("-")) current = current.substring(1);
        else if (!current.equals("0")) current = "-" + current;
    }

    private void percent() {
        double v = Double.parseDouble(current);
        current = fmt.format(v / 100);
    }

    private void root() {
        double v = Double.parseDouble(current);
        if (v < 0) current = "Error";
        else current = fmt.format(Math.sqrt(v));
    }

    private void setOperator(String optr) {

        if (optr.equals("×")) optr = "*";
        if (optr.equals("÷")) optr = "/";

        previous = Double.parseDouble(current);
        operator = optr;
        enteringSecond = false;

        updateDisplay();
    }

    private void calculate() {
        if (operator.isEmpty()) return;

        double curr = Double.parseDouble(current);
        double result = 0;

        switch (operator) {
            case "+": result = previous + curr; break;
            case "-": result = previous - curr; break;
            case "*": result = previous * curr; break;
            case "/":
                if (curr == 0) {
                    current = "Error";
                    operator = "";
                    enteringSecond = false;
                    return;
                }
                result = previous / curr;
                break;
        }

        current = fmt.format(result);
        operator = "";
        enteringSecond = false;
    }

    private void updateDisplay() {
        if (!operator.isEmpty() && enteringSecond) {
            // Example: "100 + 20"
            display.setText(fmt.format(previous) + " " + operator + " " + current);
        } else if (!operator.isEmpty()) {
            // Example: "100 +"
            display.setText(fmt.format(previous) + " " + operator);
        } else {
            display.setText(current);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Calculator().setVisible(true));
    }
}