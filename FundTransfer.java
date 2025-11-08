import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import java.util.*;
import java.util.Date;

public class FundTransfer extends JFrame implements ActionListener {
    JTextField toAccountField, amountField;
    JButton transferBtn, backBtn;
    String pin;

    FundTransfer(String pin) {
        this.pin = pin;
        setLayout(null);

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("images/atm.png"));
        Image i1 = img.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        JLabel image = new JLabel(new ImageIcon(i1));
        image.setBounds(0, 0, 900, 800);
        add(image);

        JLabel heading = new JLabel("Enter Receiver Account and Amount");
        heading.setBounds(190, 250, 500, 30);
        heading.setFont(new Font("Times New Roman", Font.BOLD, 20));
        heading.setForeground(new Color(103, 155, 104));
        image.add(heading);

        JLabel toLabel = new JLabel("To Account No:");
        toLabel.setBounds(190, 290, 150, 25);
        toLabel.setForeground(Color.WHITE);
        image.add(toLabel);

        toAccountField = new JTextField();
        toAccountField.setFont(new Font("Times New Roman", Font.BOLD, 18));
        toAccountField.setBounds(340, 290, 180, 25);
        image.add(toAccountField);

        JLabel amtLabel = new JLabel("Amount:");
        amtLabel.setBounds(190, 330, 150, 25);
        amtLabel.setForeground(Color.WHITE);
        image.add(amtLabel);

        amountField = new JTextField();
        amountField.setFont(new Font("Times New Roman", Font.BOLD, 18));
        amountField.setBounds(340, 330, 180, 25);
        image.add(amountField);

        transferBtn = new JButton("Transfer");
        transferBtn.setBounds(400, 430, 100, 25);
        transferBtn.setBackground(new Color(103, 155, 104));
        transferBtn.setBorder(null);
        transferBtn.addActionListener(this);
        image.add(transferBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(400, 460, 100, 25);
        backBtn.setBackground(new Color(103, 155, 104));
        backBtn.setBorder(null);
        backBtn.addActionListener(this);
        image.add(backBtn);

        setSize(900, 800);
        setLocation(300, 50);
        setUndecorated(true);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == backBtn) {
            setVisible(false);
            new transaction(pin).setVisible(true);
        } else if (ae.getSource() == transferBtn) {
            String toAcc = toAccountField.getText();
            String amt = amountField.getText();
            if (toAcc.equals("") || amt.equals("")) {
                JOptionPane.showMessageDialog(null, "Please enter all details.");
                return;
            }

            int balance = 0;
            mysql c = new mysql();
            try {
                ResultSet rs = c.s.executeQuery("select * from bank where pin='" + pin + "'");
                while (rs.next()) {
                    if (rs.getString("type").equals("Deposit"))
                        balance += Integer.parseInt(rs.getString("amount"));
                    else
                        balance -= Integer.parseInt(rs.getString("amount"));
                }
            } catch (Exception e) {
                System.out.println(e);
            }

            if (Integer.parseInt(amt) > balance) {
                JOptionPane.showMessageDialog(null, "Insufficient Balance.");
            } else {
                try {
                    Date date = new Date();
                    c.s.executeUpdate("insert into bank values('" + pin + "','" + date + "','Transfer Out','" + amt + "')");
                    c.s.executeUpdate("insert into bank values('" + toAcc + "','" + date + "','Transfer In','" + amt + "')");
                    JOptionPane.showMessageDialog(null, "Rs. " + amt + " transferred successfully!");
                    setVisible(false);
                    new transaction(pin).setVisible(true);
                } catch (Exception e) {
                    System.out.println(e);
                }
            }
        }
    }

    public static void main(String[] args) {
        new FundTransfer("");
    }
}
