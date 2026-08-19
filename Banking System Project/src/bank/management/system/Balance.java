package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Balance extends JFrame implements ActionListener {
    JLabel labelHeading, labelBalance;
    JButton buttonBack;
    AccountCalculation userAccount;

    public Balance(AccountCalculation userAccount) {
        super("Balance Enquiry");
        this.userAccount = userAccount;

        // Heading
        labelHeading = new JLabel("YOUR CURRENT BALANCE");
        labelHeading.setFont(new Font("Times New Roman", Font.BOLD, 20));
        labelHeading.setBounds(130, 30, 350, 30);
        add(labelHeading);

        // Balance Display
        double currentBalance = (userAccount != null) ? userAccount.getBalance() : 0.0;
        labelBalance = new JLabel("Tk " + currentBalance);
        labelBalance.setFont(new Font("Times New Roman", Font.BOLD, 26));
        labelBalance.setForeground(new Color(30, 90, 140));
        labelBalance.setBounds(180, 80, 250, 40);
        add(labelBalance);

        // Back Button
        buttonBack = new JButton("Back");
        buttonBack.setFont(new Font("Times New Roman", Font.BOLD, 16));
        buttonBack.setBounds(210, 160, 110, 35);
        buttonBack.setFocusable(false);
        buttonBack.addActionListener(this);
        add(buttonBack);

        // Frame Setup
        getContentPane().setBackground(Color.LIGHT_GRAY);
        setLayout(null);
        setSize(550, 280);
        setLocation(450, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == buttonBack) {
            dispose();
            new Services(userAccount);
        }
    }

    public static void main(String[] args) {
        AccountCalculation testAccount = new AccountCalculation("101", 5000.0);

        new Balance(testAccount);
    }
}
