package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Deposit extends JFrame implements ActionListener {
    JTextField textAmount;
    JButton buttonDeposit, buttonBack;
    AccountCalculation userAccount;

    public Deposit(AccountCalculation userAccount) {
        super("Deposit Money");
        this.userAccount = userAccount;

        JLabel label = new JLabel("Enter Deposit Amount:");
        label.setFont(new Font("Times New Roman", Font.BOLD, 20));
        label.setBounds(150, 40, 300, 30);
        add(label);

        textAmount = new JTextField();
        textAmount.setFont(new Font("Times New Roman", Font.BOLD, 18));
        textAmount.setBounds(150, 90, 250, 40);
        add(textAmount);

        buttonDeposit = new JButton("Deposit");
        buttonDeposit.setFont(new Font("Times New Roman", Font.BOLD, 18));
        buttonDeposit.setBounds(150, 160, 110, 40);
        buttonDeposit.addActionListener(this);
        add(buttonDeposit);

        buttonBack = new JButton("Back");
        buttonBack.setFont(new Font("Times New Roman", Font.BOLD, 18));
        buttonBack.setBounds(290, 160, 110, 40);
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
        } else if (e.getSource() == buttonDeposit) {
            try {
                double amount = Double.parseDouble(textAmount.getText().trim());
                if (userAccount.deposit(amount)) {
                    JOptionPane.showMessageDialog(null, "Successfully Deposited: Tk " + amount);
                    dispose();
                    new Services(userAccount);
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Amount!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Please enter a valid number!");
            }
        }
    }
    public static void main(String[] args) {
        AccountCalculation testAccount = new AccountCalculation("101", 5000.0);

        new Deposit(testAccount);
    }
}
