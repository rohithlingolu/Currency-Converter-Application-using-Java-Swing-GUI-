import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class CurrencyConverter extends JFrame {

    JTextField userNameField, amountField, resultField;
    JComboBox<String> fromCurrency, toCurrency;
    JTextArea historyArea;

    // Simple fixed exchange rates (for learning purpose)
    double USD = 1.0;
    double INR = 83.0;
    double EUR = 0.92;

    ArrayList<String> transactionHistory = new ArrayList<>();

    public CurrencyConverter() {

        setTitle("Currency Converter");
        setSize(500, 500);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // User Profile
        JLabel userLabel = new JLabel("User Name:");
        userLabel.setBounds(30, 20, 100, 25);
        add(userLabel);

        userNameField = new JTextField();
        userNameField.setBounds(140, 20, 150, 25);
        add(userNameField);

        // Amount
        JLabel amountLabel = new JLabel("Amount:");
        amountLabel.setBounds(30, 60, 100, 25);
        add(amountLabel);

        amountField = new JTextField();
        amountField.setBounds(140, 60, 150, 25);
        add(amountField);

        // From Currency
        JLabel fromLabel = new JLabel("From:");
        fromLabel.setBounds(30, 100, 100, 25);
        add(fromLabel);

        fromCurrency = new JComboBox<>(new String[]{"USD", "INR", "EUR"});
        fromCurrency.setBounds(140, 100, 150, 25);
        add(fromCurrency);

        // To Currency
        JLabel toLabel = new JLabel("To:");
        toLabel.setBounds(30, 140, 100, 25);
        add(toLabel);

        toCurrency = new JComboBox<>(new String[]{"USD", "INR", "EUR"});
        toCurrency.setBounds(140, 140, 150, 25);
        add(toCurrency);

        // Convert Button
        JButton convertBtn = new JButton("Convert");
        convertBtn.setBounds(140, 180, 150, 30);
        add(convertBtn);

        // Result
        JLabel resultLabel = new JLabel("Result:");
        resultLabel.setBounds(30, 230, 100, 25);
        add(resultLabel);

        resultField = new JTextField();
        resultField.setBounds(140, 230, 150, 25);
        resultField.setEditable(false);
        add(resultField);

        // Transaction History
        JLabel historyLabel = new JLabel("Transaction History:");
        historyLabel.setBounds(30, 270, 200, 25);
        add(historyLabel);

        historyArea = new JTextArea();
        JScrollPane scroll = new JScrollPane(historyArea);
        scroll.setBounds(30, 300, 420, 140);
        add(scroll);

        // Button Action
        convertBtn.addActionListener(e -> convertCurrency());

        setVisible(true);
    }

    void convertCurrency() {
        try {
            double amount = Double.parseDouble(amountField.getText());
            String from = fromCurrency.getSelectedItem().toString();
            String to = toCurrency.getSelectedItem().toString();

            double fromRate = getRate(from);
            double toRate = getRate(to);

            double convertedAmount = (amount / fromRate) * toRate;
            resultField.setText(String.format("%.2f", convertedAmount));

            String record = userNameField.getText() + " | " +
                    amount + " " + from + " → " +
                    convertedAmount + " " + to;

            transactionHistory.add(record);
            historyArea.append(record + "\n");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid input");
        }
    }

    double getRate(String currency) {
        switch (currency) {
            case "USD": return USD;
            case "INR": return INR;
            case "EUR": return EUR;
        }
        return 1;
    }

    public static void main(String[] args) {
        new CurrencyConverter();
    }
}
