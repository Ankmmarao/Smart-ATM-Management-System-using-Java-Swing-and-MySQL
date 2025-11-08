import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import java.util.*;
import java.util.Date;

public class BillPayment extends JFrame implements ActionListener {
    JTextField billType, billAmount;
    JButton payBtn, backBtn;
    String pin;

    BillPayment(String pin) {
        this.pin = pin;
        setLayout(null);

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("images/atm.png"));
        Image i1 = img.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        JLabel image = new JLabel(new ImageIcon(i1));
        image.setBounds(0, 0, 900, 800);
        add(image);

        JLabel heading = new JLabel("Bill Payment Portal");
        heading.setBounds(260, 250, 400, 30);
        heading.setFont(new Font("Times New Roman", Font.BOLD, 20));
        heading.setForeground(new Color(103, 155, 104));
        image.add(heading);

        JLabel billTypeLabel = new JLabel("Bill Type:");
        billTypeLabel.setBounds(200, 300, 100, 25);
        billTypeLabel.setForeground(Color.WHITE);
        image.add(billTypeLabel);

        billType = new JTextField();
        billType.setFont(new Font("Times New Roman", Font.BOLD, 18));
        billType.setBounds(320, 300, 180, 25);
        image.add(billType);

        JLabel amountLabel = new JLabel("Amount:");
        amountLabel.setBounds(200, 340, 100, 25);
        amountLabel.setForeground(Color.WHITE);
        image.add(amountLabel);

        billAmount = new JTextField();
        billAmount.setFont(new Font("Times New Roman", Font.BOLD, 18));
        billAmount.setBounds(320, 340, 180, 25);
        image.add(billAmount);

        payBtn = new JButton("Pay");
        payBtn.setBounds(400, 430, 100, 25);
        payBtn.setBackground(new Color(103, 155, 104));
        payBtn.setBorder(null);
        payBtn.addActionListener(this);
        image.add(payBtn);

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
        } else if (ae.getSource() == payBtn) {
            String type = billType.getText();
            String amt = billAmount.getText();
            if (type.equals("") || amt.equals("")) {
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
                JOptionPane.showMessageDialog(null, "Insufficient Balance to pay bill.");
            } else {
                try {
                    Date date = new Date();
                    String query = "insert into bank values('" + pin + "','" + date + "','" + type + " Bill Payment','" + amt + "')";
                    c.s.executeUpdate(query);
                    JOptionPane.showMessageDialog(null, type + " Bill of Rs. " + amt + " paid successfully!");
                    setVisible(false);
                    new transaction(pin).setVisible(true);
                } catch (Exception e) {
                    System.out.println(e);
                }
            }
        }
    }

    public static void main(String[] args) {
        new BillPayment("");
    }
}
