import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class transaction extends JFrame implements ActionListener {

    JButton deposit, fastCash, withdraw, statement, pinChange, balance, exit;
    JButton fundTransfer, billPayment, loanRequest, history; // ✅ Added history button
    String pin;

    transaction(String pin) {
        this.pin = pin;
        setLayout(null);

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("images/atm.png"));
        Image i1 = img.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i1);

        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 800);
        add(image);

        JLabel heading = new JLabel("Please select a Transaction");
        heading.setBounds(230, 250, 400, 50);
        heading.setFont(new Font("Times New Roman", Font.BOLD, 18));
        heading.setForeground(Color.white);
        image.add(heading);

        // Existing buttons
        deposit = new JButton("Deposit");
        deposit.setBounds(180, 370, 100, 25);
        designButton(deposit, image);

        withdraw = new JButton("Cash Withdraw");
        withdraw.setBounds(400, 370, 100, 25);
        designButton(withdraw, image);

        fastCash = new JButton("Fast Cash");
        fastCash.setBounds(180, 400, 100, 25);
        designButton(fastCash, image);

        statement = new JButton("Mini Statement");
        statement.setBounds(400, 400, 100, 25);
        designButton(statement, image);

        pinChange = new JButton("Pin Change");
        pinChange.setBounds(180, 430, 100, 25);
        designButton(pinChange, image);

        balance = new JButton("Balance Enquiry");
        balance.setBounds(400, 430, 100, 25);
        designButton(balance, image);

        // ✅ New Buttons
        fundTransfer = new JButton("Fund Transfer");
        fundTransfer.setBounds(180, 460, 100, 25);
        designButton(fundTransfer, image);

        billPayment = new JButton("Bill Payment");
        billPayment.setBounds(400, 460, 100, 25);
        designButton(billPayment, image);

        loanRequest = new JButton("Loan Request");
        loanRequest.setBounds(180, 490, 100, 25);
        designButton(loanRequest, image);

        // ✅ Transaction History button
        history = new JButton("Full History");
        history.setBounds(400, 490, 100, 25);
        designButton(history, image);

        exit = new JButton("Exit");
        exit.setBounds(290, 520, 100, 25);
        designButton(exit, image);

        setSize(900, 800);
        setLocation(300, 50);
        setUndecorated(true);
        setVisible(true);
    }

    void designButton(JButton btn, JLabel image) {
        btn.setBackground(new Color(103, 155, 104));
        btn.setBorder(null);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.addActionListener(this);
        image.add(btn);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == exit) {
            System.exit(0);
        } else if (ae.getSource() == deposit) {
            setVisible(false);
            new deposit(pin).setVisible(true);
        } else if (ae.getSource() == withdraw) {
            setVisible(false);
            new withdraw(pin).setVisible(true);
        } else if (ae.getSource() == fastCash) {
            setVisible(false);
            new FastCash(pin).setVisible(true);
        } else if (ae.getSource() == pinChange) {
            setVisible(false);
            new PinChange(pin).setVisible(true);
        } else if (ae.getSource() == balance) {
            setVisible(false);
            new BalanceEnq(pin).setVisible(true);
        } else if (ae.getSource() == statement) {
            new MiniStatement(pin).setVisible(true);
        } 
        // ✅ New Features
        else if (ae.getSource() == fundTransfer) {
            setVisible(false);
            new FundTransfer(pin).setVisible(true);
        } else if (ae.getSource() == billPayment) {
            setVisible(false);
            new BillPayment(pin).setVisible(true);
        } else if (ae.getSource() == loanRequest) {
            setVisible(false);
            new LoanRequest(pin).setVisible(true);
        } else if (ae.getSource() == history) {
            setVisible(false);
            new TransactionHistory(pin).setVisible(true);
        }
    }

    public static void main(String args[]) {
        new transaction("");
    }
}
