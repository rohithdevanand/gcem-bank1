package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class FastCash extends JFrame implements ActionListener {

    JButton b1, b2, b3, b4, b5, b6, b7;
    String pin;

    FastCash(String pin) {
        this.pin = pin;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1550, 830, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l3 = new JLabel(i3);
        l3.setBounds(0, 0, 1550, 830);
        add(l3);

        JLabel label = new JLabel("   SELECT  CREDIT  AMOUNT");
        label.setBounds(445, 180, 700, 35);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("System", Font.BOLD, 23));
        l3.add(label);

        b1 = new JButton("Rs. 10000");
        b1.setForeground(Color.WHITE);
        b1.setBackground(new Color(65, 125, 128));
        b1.setBounds(410, 274, 150, 35);
        b1.addActionListener(this);
        l3.add(b1);

        b2 = new JButton("Rs. 50000");
        b2.setForeground(Color.WHITE);
        b2.setBackground(new Color(65, 125, 128));
        b2.setBounds(700, 274, 150, 35);
        b2.addActionListener(this);
        l3.add(b2);

        b3 = new JButton("Rs. 100000");
        b3.setForeground(Color.WHITE);
        b3.setBackground(new Color(65, 125, 128));
        b3.setBounds(410, 318, 150, 35);
        b3.addActionListener(this);
        l3.add(b3);

        b4 = new JButton("Rs. 20000");
        b4.setForeground(Color.WHITE);
        b4.setBackground(new Color(65, 125, 128));
        b4.setBounds(700, 318, 150, 35);
        b4.addActionListener(this);
        l3.add(b4);

        b5 = new JButton("Rs. 60000");
        b5.setForeground(Color.WHITE);
        b5.setBackground(new Color(65, 125, 128));
        b5.setBounds(410, 362, 150, 35);
        b5.addActionListener(this);
        l3.add(b5);

        b6 = new JButton("Rs. 70000");
        b6.setForeground(Color.WHITE);
        b6.setBackground(new Color(65, 125, 128));
        b6.setBounds(700, 362, 150, 35);
        b6.addActionListener(this);
        l3.add(b6);

        b7 = new JButton("BACK");
        b7.setForeground(Color.WHITE);
        b7.setBackground(new Color(65, 125, 128));
        b7.setBounds(700, 406, 150, 35);
        b7.addActionListener(this);
        l3.add(b7);

        setLayout(null);
        setSize(1550, 1080);
        setLocation(0, 0);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b7) {
            setVisible(false);
            new main_Class(pin);
        } else {
            String amount = ((JButton) e.getSource()).getText().substring(4).trim();
            Connn c = new Connn();
            Date date = new Date();

            try {
                ResultSet resultSet = c.statement.executeQuery("select * from credit where pin = '" + pin + "'");
                int totalBorrowed = 0;
                int totalRepaid = 0;

                while (resultSet.next()) {
                    String type = resultSet.getString("type");
                    int amt = Integer.parseInt(resultSet.getString("amount"));
                    if (type.equalsIgnoreCase("Repaid")) {
                        totalRepaid += amt;
                    } else {
                        totalBorrowed += amt;
                    }
                }

                // Use the new faster-decreasing score logic
                int score = calculateScoreLogic(totalBorrowed, totalRepaid);

                if (score < 400) { // Raised the limit to make it harder to borrow
                    JOptionPane.showMessageDialog(null, "Insufficient Credit Score: " + score + "\nMinimum 400 required to take more credit.");
                    return;
                }

                c.statement.executeUpdate("insert into credit values('" + pin + "','" + date + "', 'Credit', '" + amount + "')");
                c.statement.executeUpdate("insert into bank values('" + pin + "','" + date + "', 'Deposit', '" + amount + "')");

                JOptionPane.showMessageDialog(null, "Rs. " + amount + " Credited successfully.\nUpdated Score: " + calculateScoreLogic(totalBorrowed + Integer.parseInt(amount), totalRepaid));

                setVisible(false);
                new main_Class(pin);

            } catch (Exception E) {
                E.printStackTrace();
            }
        }
    }

    // FAST DECREASING LOGIC
    private int calculateScoreLogic(int borrowed, int repaid) {
        int baseScore = 900;
        int netDebt = borrowed - repaid;

        if (netDebt <= 0) return 900;

        // Penalty: Lose 50 points for every Rs. 5000 of unpaid debt
        // You can change 5000 to 2000 to make it drop EVEN FASTER
        int penalty = (netDebt / 5000) * 50;

        int finalScore = baseScore - penalty;

        // Keep score between 0 and 900
        return Math.max(0, Math.min(finalScore, 900));
    }

    public static void main(String[] args) {
        new FastCash("");
    }
}