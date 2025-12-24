package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Minicredit extends JFrame implements ActionListener {
    String pin;
    JButton button;

    Minicredit(String pin) {
        this.pin = pin;
        getContentPane().setBackground(new Color(255, 204, 204));
        setSize(400, 600);
        setLocation(20, 20);
        setLayout(null);

        JLabel label1 = new JLabel();
        label1.setBounds(20, 100, 400, 300); // Increased height for more transactions
        add(label1);

        JLabel label2 = new JLabel("GCEM CREDIT STATEMENTS");
        label2.setFont(new Font("System", Font.BOLD, 15));
        label2.setBounds(80, 20, 250, 20);
        add(label2);

        JLabel label3 = new JLabel();
        label3.setBounds(20, 60, 300, 20);
        add(label3);

        JLabel label4 = new JLabel();
        label4.setBounds(20, 450, 300, 25);
        label4.setFont(new Font("System", Font.BOLD, 16));
        add(label4);

        try {
            Connn c = new Connn();
            ResultSet resultSet = c.statement.executeQuery("select * from login where pin = '" + pin + "'");
            while (resultSet.next()) {
                label3.setText("Card Number:  " + resultSet.getString("card_number").substring(0, 4) + "XXXXXXXX" + resultSet.getString("card_number").substring(12));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // --- NEW LOGIC FOR CREDIT SCORE ---
        int totalBorrowed = 0;
        int totalRepaid = 0;

        try {
            Connn c = new Connn();
            ResultSet resultSet = c.statement.executeQuery("select * from credit where pin = '" + pin + "'");

            StringBuilder transactionsHTML = new StringBuilder("<html>");

            while (resultSet.next()) {
                String type = resultSet.getString("type");
                int amount = Integer.parseInt(resultSet.getString("amount"));
                String date = resultSet.getString("date");

                transactionsHTML.append(date).append("&nbsp;&nbsp;").append(type).append("&nbsp;&nbsp;").append(amount).append("<br>");

                // Logic: Repaying is GOOD, Borrowing (Credit/FastCash) is DEBT
                if (type.equalsIgnoreCase("Repaid")) {
                    totalRepaid += amount;
                } else {
                    // This covers 'Credit' or 'FastCash' or any borrowing
                    totalBorrowed += amount;
                }
            }
            transactionsHTML.append("</html>");
            label1.setText(transactionsHTML.toString());

            // Calculate Score: (Repaid / Borrowed) ratio
            int score = calculateCreditScore(totalBorrowed, totalRepaid);
            label4.setText("Your Credit Score: " + score + " / 900");

            // Color Coding
            if(score >= 750) label4.setForeground(new Color(0, 128, 0)); // Dark Green
            else if(score >= 500) label4.setForeground(Color.BLUE);
            else label4.setForeground(Color.RED);

        } catch (Exception e) {
            e.printStackTrace();
        }

        button = new JButton("Exit");
        button.setBounds(20, 510, 100, 25);
        button.addActionListener(this);
        button.setBackground(Color.BLACK);
        button.setForeground(Color.WHITE);
        add(button);

        setVisible(true);
    }

    public int calculateCreditScore(int borrowed, int repaid) {
        // Base score for a new user
        if (borrowed == 0) return 750;

        // Calculation: Ratio of repayment to borrowing
        // Formula: 300 (base) + (percentage of debt paid back * 600)
        double ratio = (double) repaid / borrowed;
        int calculated = 300 + (int)(ratio * 600);

        // Constraints: Min 300, Max 900
        if (calculated > 900) return 900;
        if (calculated < 300) return 300;

        return calculated;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);
    }

    public static void main(String args[]) {
        new Minicredit("");
    }
}