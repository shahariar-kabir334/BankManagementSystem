package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.Scanner;

public class login extends JFrame implements ActionListener {
    JLabel label1,label2,label3,label4;
    JTextField text1;
    JPasswordField pass2;
    JButton button1,button2;

    login(){
        super("Bank Management System");

        //heading
        label1 = new JLabel("Welcome to Bank Management System");
        label1.setForeground(Color.WHITE);
        label1.setBounds(50,20,700,80);
        label1.setFont(new Font("Times New Roman",Font.BOLD,30));
        add(label1);

        //user id
        label2=new JLabel("UserId:  ");
        label2.setForeground(Color.WHITE);
        label2.setBounds(50,100,700,40);
        label2.setFont(new Font("Times New Roman",Font.BOLD,20));
        add(label2);

        text1= new JTextField(5);
        text1.setForeground(Color.BLACK);
        text1.setBackground(Color.LIGHT_GRAY);
        text1.setBounds(160,100,400,40);
        text1.setFont(new Font("Times New Roman",Font.BOLD,20));
        add(text1);

        //pass
        label3=new JLabel("Password:  ");
        label3.setForeground(Color.WHITE);
        label3.setBounds(50,150,700,40);
        label3.setFont(new Font("Times New Roman",Font.BOLD,20));
        add(label3);

        pass2= new JPasswordField(5);
        pass2.setForeground(Color.BLACK);
        pass2.setBackground(Color.LIGHT_GRAY);
        pass2.setBounds(160,150,400,40);
        pass2.setFont(new Font("Times New Roman",Font.BOLD,20));
        add(pass2);

        //login button
        button1= new JButton("Login");;
        button1.setForeground(Color.WHITE);
        button1.setBackground(new Color(30,90,140));
        button1.setFont(new Font("Times New Roman",Font.BOLD,20));
        button1.setBounds(200,200,200,40);
        button1.setFocusable(false);
        button1.addActionListener(this);
        add(button1);

        //Registration
        label4= new JLabel("do you have account?else");
        label4.setForeground(Color.LIGHT_GRAY);
        label4.setFont(new Font("Times New Roman",Font.BOLD,15));
        label4.setBounds(50,250,400,40);
        add(label4);

        button2= new JButton("Register");
        button2.setForeground(Color.WHITE);
        button2.setBackground(new Color(30,90,140));
        button2.setFont(new Font("Times New Roman",Font.BOLD,20));
        button2.setBounds(200,300,200,40);
        button2.setFocusable(false);
        button2.addActionListener(this);
        add(button2);


        //bg image
        ImageIcon ic11 =new ImageIcon(ClassLoader.getSystemResource("icon/bg5.jpeg"));
        Image ic22=ic11.getImage().getScaledInstance(900,900,Image.SCALE_DEFAULT);
        ImageIcon ic33=new ImageIcon(ic22);
        JLabel image1=new JLabel(ic33);
        image1.setBounds(0,0,900,500);
        add(image1);


        //form
        setLayout(null);
        setSize(700,500);
        setLocation(400,200);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try{
            if(e.getSource()==button1){
                String id=text1.getText();
                String pass=new String(pass2.getPassword());

                if(id.isEmpty()||pass.isEmpty()){
                    JOptionPane.showMessageDialog(null,"Fill up Log in Info");
                    return;
                }

                File file=new File("user.txt");
                if(!file.exists()){
                    JOptionPane.showMessageDialog(null,"No Registration Found! Please Register First");
                    return;
                }

                boolean isMatch=false;
                Scanner sc=new Scanner(file);

                while(sc.hasNextLine()){
                    String line=sc.nextLine();
                    String[] data=line.split(" ");

                    if(data.length>=2){
                       String sid=data[0].trim();
                        String spass=data[1].trim();

                        if(sid.equals(id)&& spass.equals(pass)){
                            isMatch=true;
                            break;
                        }
                    }

                }
                sc.close();
                if(isMatch){

                    double initialBalance = 500.0;
                    AccountCalculation userAccount = new AccountCalculation(id, initialBalance);
                    dispose();
                   // setVisible(false);
                    new Services(userAccount);
                }
                else{
                    JOptionPane.showMessageDialog(null,"Wrong Username or Password");
                }
            }
            else if(e.getSource()==button2){
                setVisible(false);
                new Registration().setVisible(true);
            }

        }catch(Exception E){
                E.printStackTrace();
        }
    }

    public static void main(String args[]){

        new login();
    }
}
