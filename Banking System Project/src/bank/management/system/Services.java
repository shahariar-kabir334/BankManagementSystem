package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Services extends JFrame implements ActionListener {
    JButton balance,deposit,withdraw,fundTransfer,transactionHistory,backbtn;
    AccountCalculation userAccount;

    Services(AccountCalculation userAccount) {
        super("Management System");
        this.userAccount = userAccount;


        //balance button
        balance=new JButton("Balance");
        balance.setBounds(30,20,300,70);
        balance.setFont(new Font("Times New Roman",Font.BOLD,30));
        balance.setBackground(Color.lightGray);
        balance.addActionListener(this);
        add(balance);

        //Deposit button
        deposit=new JButton("Deposit");
        deposit.setBounds(350,20,300,70);
        deposit.setFont(new Font("Times New Roman",Font.BOLD,30));
        deposit.setBackground(Color.lightGray);
        deposit.addActionListener(this);
        add(deposit);

        //withdraw button
        withdraw=new JButton("Withdraw");
        withdraw.setBounds(30,120,300,70);
        withdraw.setFont(new Font("Times New Roman",Font.BOLD,30));
        withdraw.setBackground(Color.lightGray);
        withdraw.addActionListener(this);
        add(withdraw);

        //fund transfer
        fundTransfer=new JButton("Fund Transfer");
        fundTransfer.setBounds(350,120,300,70);
        fundTransfer.setFont(new Font("Times New Roman",Font.BOLD,30));
        fundTransfer.setBackground(Color.lightGray);
        fundTransfer.addActionListener(this);
        add(fundTransfer);


        //transaction history
        transactionHistory=new JButton("Transaction History");
        transactionHistory.setBounds(100,220,500,70);
        transactionHistory.setBackground(Color.lightGray);
        transactionHistory.setFont(new Font("Times New Roman",Font.BOLD,30));
        transactionHistory.addActionListener(this);
        add(transactionHistory);


        //back Button
        backbtn=new JButton("Exit");
        backbtn.setBounds(30,400,100,40);
        backbtn.setBackground(Color.lightGray);
        backbtn.addActionListener(this);
        add(backbtn);

        getContentPane().setBackground(Color.DARK_GRAY);
        setLayout(null);
        setSize(700,500);
        setLocation(400,200);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e){
        try {
            if (e.getSource() == backbtn) {
                dispose();
                new login();
            } else if (e.getSource() == deposit) {
                dispose();
                new Deposit(userAccount);
            } else if (e.getSource() == withdraw) {
                dispose();
                new Withdraw(userAccount);
            } else if (e.getSource() == fundTransfer) {
                dispose();
                new FundTransfer(userAccount);
            } else if (e.getSource() == transactionHistory) {
                dispose();
                new TransactionHistory(userAccount);
            } else if (e.getSource() == balance) {
                dispose();
                new Balance(userAccount);
            }

        }catch(Exception ex){
            ex.printStackTrace();
        }
    }

    public static void main(String args[]) {
        AccountCalculation tempAccount = new AccountCalculation("Guest", 5000.0);
        new Services(tempAccount);
    }
}
