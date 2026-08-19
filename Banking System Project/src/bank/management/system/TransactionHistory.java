package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class TransactionHistory extends JFrame implements ActionListener {
    JButton buttonBack;
    AccountCalculation userAccount;

    public TransactionHistory(AccountCalculation userAccount) {
        super("Transaction History");
        this.userAccount = userAccount;

        JLabel labelHeading = new JLabel("YOUR TRANSACTION HISTORY");
        labelHeading.setFont(new Font("Times New Roman", Font.BOLD, 20));
        labelHeading.setBounds(130, 20, 350, 30);
        add(labelHeading);

        DefaultListModel<String> listModel = new DefaultListModel<>();
        for (String record : userAccount.getHistory()) {
            listModel.addElement(record);
        }

        JList<String> historyList = new JList<>(listModel);
        historyList.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        JScrollPane scrollPane = new JScrollPane(historyList);
        scrollPane.setBounds(50, 60, 480, 220);
        add(scrollPane);

        buttonBack = new JButton("Back");
        buttonBack.setFont(new Font("Times New Roman", Font.BOLD, 16));
        buttonBack.setBounds(230, 300, 110, 35);
        buttonBack.addActionListener(this);
        add(buttonBack);

        setLayout(null);
        setSize(600, 400);
        setLocation(450, 200);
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

        new TransactionHistory(testAccount);
    }

}