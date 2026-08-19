package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Withdraw extends JFrame implements ActionListener {
    JTextField textAmount;
    JButton buttonWithdraw, buttonBack;
    AccountCalculation userAccount;

    public Withdraw(AccountCalculation userAccount) {
        super("Withdraw Money");
        this.userAccount = userAccount;

        JLabel label = new JLabel("Enter Withdrawal Amount:");
        label.setFont(new Font("Times New Roman", Font.BOLD, 20));
        label.setBounds(140, 40, 300, 30);
        add(label);

        textAmount = new JTextField();
        textAmount.setFont(new Font("Times New Roman", Font.BOLD, 18));
        textAmount.setBounds(140, 90, 260, 40);
        add(textAmount);

        buttonWithdraw = new JButton("Withdraw");
        buttonWithdraw.setFont(new Font("Times New Roman", Font.BOLD, 18));
        buttonWithdraw.setBounds(140, 160, 120, 40);
        buttonWithdraw.addActionListener(this);
        add(buttonWithdraw);

        buttonBack = new JButton("Back");
        buttonBack.setFont(new Font("Times New Roman", Font.BOLD, 18));
        buttonBack.setBounds(280, 160, 120, 40);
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
        } else if (e.getSource() == buttonWithdraw) {
            try {
                double amount = Double.parseDouble(textAmount.getText().trim());
                if (userAccount.withdraw(amount)) {
                    JOptionPane.showMessageDialog(null, "Successfully Withdrawn: Tk " + amount);
                    dispose();
                    new Services(userAccount);
                } else {
                    JOptionPane.showMessageDialog(null, "Insufficient Balance or Invalid Amount!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Please enter a valid number!");
            }
        }
    }
    public static void main(String[] args) {
        AccountCalculation testAccount = new AccountCalculation("101", 5000.0);

        new Withdraw(testAccount);
    }
}