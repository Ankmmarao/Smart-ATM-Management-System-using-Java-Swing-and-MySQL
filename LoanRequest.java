import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import java.util.*;
import java.util.Date;
import java.sql.Timestamp;
public class LoanRequest extends JFrame implements ActionListener {
    JTextField salaryField, loanAmountField;
    JButton applyBtn, backBtn;
    String pin;

    LoanRequest(String pin) {
        this.pin = pin;
        setLayout(null);

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("images/atm.png"));
        Image i1 = img.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        JLabel image = new JLabel(new ImageIcon(i1));
        image.setBounds(0, 0, 900, 800);
        add(image);

        JLabel heading = new JLabel("Loan Request Form");
        heading.setBounds(270, 250, 400, 30);
        heading.setFont(new Font("Times New Roman", Font.BOLD, 20));
        heading.setForeground(new Color(103, 155, 104));
        image.add(heading);

        JLabel salaryLabel = new JLabel("Monthly Salary:");
        salaryLabel.setBounds(200, 300, 150, 25);
        salaryLabel.setForeground(Color.WHITE);
        image.add(salaryLabel);

        salaryField = new JTextField();
        salaryField.setFont(new Font("Times New Roman", Font.BOLD, 18));
        salaryField.setBounds(350, 300, 180, 25);
        image.add(salaryField);

        JLabel loanLabel = new JLabel("Loan Amount:");
        loanLabel.setBounds(200, 340, 150, 25);
        loanLabel.setForeground(Color.WHITE);
        image.add(loanLabel);

        loanAmountField = new JTextField();
        loanAmountField.setFont(new Font("Times New Roman", Font.BOLD, 18));
        loanAmountField.setBounds(350, 340, 180, 25);
        image.add(loanAmountField);

        applyBtn = new JButton("Apply");
        applyBtn.setBounds(400, 430, 100, 25);
        applyBtn.setBackground(new Color(103, 155, 104));
        applyBtn.setBorder(null);
        applyBtn.addActionListener(this);
        image.add(applyBtn);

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
        } else if (ae.getSource() == applyBtn) {
            String salary = salaryField.getText();
            String loanAmt = loanAmountField.getText();
            if (salary.equals("") || loanAmt.equals("")) {
                JOptionPane.showMessageDialog(null, "Please fill all fields.");
                return;
            }

            int s = Integer.parseInt(salary);
            int l = Integer.parseInt(loanAmt);
            String status = (l <= s * 10) ? "Approved" : "Rejected";

            mysql c = new mysql();
            try {
            	Timestamp date = new Timestamp(System.currentTimeMillis());

            	String query = "insert into loans(pin, salary, loan_amount, status, date) "
            	             + "values('" + pin + "', '" + salary + "', '" + loanAmt + "', '" + status + "', '" + date + "')";
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Loan Request " + status + "!");
                setVisible(false);
                new transaction(pin).setVisible(true);
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }

    public static void main(String[] args) {
        new LoanRequest("");
    }
}
