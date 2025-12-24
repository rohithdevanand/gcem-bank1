package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class Repay extends JFrame implements ActionListener {

    String pin;
    TextField textField;
    JButton b1, b2;

    Repay(String pin) {
        this.pin = pin;
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1550, 830, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l3 = new JLabel(i3);
        l3.setBounds(0, 0, 1550, 830);
        add(l3);

        JLabel label2 = new JLabel("PLEASE ENTER YOUR AMOUNT TO REPAY");
        label2.setForeground(Color.WHITE);
        label2.setFont(new Font("System", Font.BOLD, 16));
        label2.setBounds(460, 220, 400, 35);
        l3.add(label2);

        textField = new TextField();
        textField.setBackground(new Color(65, 125, 128));
        textField.setForeground(Color.WHITE);
        textField.setBounds(460, 260, 320, 25);
        textField.setFont(new Font("Raleway", Font.BOLD, 22));
        l3.add(textField);

        b1 = new JButton("REPAY CREDIT");
        b1.setBounds(700, 362, 150, 35);
        b1.setBackground(new Color(65, 125, 128));
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        l3.add(b1);

        b2 = new JButton("BACK");
        b2.setBounds(700, 406, 150, 35);
        b2.setBackground(new Color(65, 125, 128));
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        l3.add(b2);

        setLayout(null);
        setSize(1550, 1080);
        setLocation(0, 0);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1) {
            try {
                String amount = textField.getText();
                Date date = new Date();

                if (amount.equals("")) {
                    JOptionPane.showMessageDialog(null, "Please enter the Amount");
                    return;
                }

                Connn c = new Connn();

                // --- STEP 1: CHECK CURRENT BANK BALANCE ---
                ResultSet rs = c.statement.executeQuery("select * from bank where pin = '" + pin + "'");
                int balance = 0;
                while (rs.next()) {
                    if (rs.getString("type").equals("Deposit")) {
                        balance += Integer.parseInt(rs.getString("amount"));
                    } else {
                        balance -= Integer.parseInt(rs.getString("amount"));
                    }
                }

                int repayAmt = Integer.parseInt(amount);
                if (balance < repayAmt) {
                    JOptionPane.showMessageDialog(null, "Insufficient Balance in Bank Account");
                    return;
                }

                // --- STEP 2: DEDUCT FROM BANK TABLE ---
                // We log this as a 'Withdraw' so the account balance actually goes down
                c.statement.executeUpdate("insert into bank values('" + pin + "', '" + date + "', 'Withdraw', '" + amount + "')");

                // --- STEP 3: LOG IN CREDIT TABLE ---
                c.statement.executeUpdate("insert into credit values('" + pin + "', '" + date + "', 'Repaid', '" + amount + "')");

                JOptionPane.showMessageDialog(null, "Rs. " + amount + " Repaid Successfully");
                setVisible(false);
                new main_Class(pin);

            } catch (Exception E) {
                E.printStackTrace();
            }
        } else if (e.getSource() == b2) {
            setVisible(false);
            new main_Class(pin);
        }
    }

    public static void main(String[] args) {
        new Repay("");
    }
}