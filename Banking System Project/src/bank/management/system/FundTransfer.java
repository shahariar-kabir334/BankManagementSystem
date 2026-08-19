package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FundTransfer extends JFrame implements ActionListener {
    JTextField textReceiver, textAmount;
    JButton buttonTransfer, buttonBack;
    AccountCalculation userAccount;

    public FundTransfer(AccountCalculation userAccount) {
        super("Fund Transfer");
        this.userAccount = userAccount;

        JLabel label1 = new JLabel("Receiver User ID:");
        label1.setFont(new Font("Times New Roman", Font.BOLD, 18));
        label1.setBounds(80, 40, 180, 30);
        add(label1);

        textReceiver = new JTextField();
        textReceiver.setFont(new Font("Times New Roman", Font.BOLD, 16));
        textReceiver.setBounds(250, 40, 200, 35);
        add(textReceiver);

        JLabel label2 = new JLabel("Transfer Amount:");
        label2.setFont(new Font("Times New Roman", Font.BOLD, 18));
        label2.setBounds(80, 95, 180, 30);
        add(label2);

        textAmount = new JTextField();
        textAmount.setFont(new Font("Times New Roman", Font.BOLD, 16));
        textAmount.setBounds(250, 95, 200, 35);
        add(textAmount);

        buttonTransfer = new JButton("Transfer");
        buttonTransfer.setFont(new Font("Times New Roman", Font.BOLD, 18));
        buttonTransfer.setBounds(140, 170, 120, 40);
        buttonTransfer.addActionListener(this);
        add(buttonTransfer);

        buttonBack = new JButton("Back");
        buttonBack.setFont(new Font("Times New Roman", Font.BOLD, 18));
        buttonBack.setBounds(280, 170, 120, 40);
        buttonBack.addActionListener(this);
        add(buttonBack);

        setLayout(null);
        setSize(550, 300);
        setLocation(450, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == buttonBack) {
            dispose();
            new Services(userAccount);
        } else if (e.getSource() == buttonTransfer) {
            String receiver = textReceiver.getText().trim();
            String amtStr = textAmount.getText().trim();

            if (receiver.isEmpty() || amtStr.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Fill up all fields!");
                return;
            }

            try {
                double amount = Double.parseDouble(amtStr);
                if (userAccount.transfer(receiver, amount)) {
                    JOptionPane.showMessageDialog(null, "Transferred Tk " + amount + " to " + receiver);
                    dispose();
                    new Services(userAccount);
                } else {
                    JOptionPane.showMessageDialog(null, "Insufficient Balance or Invalid Amount!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Enter valid numbers for amount!");
            }
        }
    }
    public static void main(String[] args) {
        AccountCalculation testAccount = new AccountCalculation("101", 5000.0);

        new FundTransfer(testAccount);
    }
}