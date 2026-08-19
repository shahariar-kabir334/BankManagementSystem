package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Registration extends JFrame implements ActionListener {
    JLabel labelHead,labelName,labelFName,labelMName,labelG,labelEmail,labelNID;
    JTextField textName,textFName,textMName,textEmail,textNID;
    JRadioButton r1,r2;
    JButton submitButton,backButton;

    Registration(){
        super("Application Form");

        //heading
        labelHead = new JLabel("Application Form");
        labelHead.setFont(new Font("Times New Roman", Font.BOLD, 30));
        labelHead.setBounds(50,20,400,40);
        add(labelHead);

        //name
        labelName=new JLabel("Name:");
        labelName.setForeground(Color.BLACK);
        labelName.setFont(new Font("Times New Roman", Font.BOLD, 20));
        labelName.setBounds(50,100,400,40);
        add(labelName);

        textName=new JTextField(15);
        textName.setBounds(200,100,400,30);
        textName.setFont(new Font("Times New Roman", Font.BOLD, 15));
        add(textName);

        //Father's Name
        labelFName=new JLabel("Father's Name:");
        labelFName.setForeground(Color.BLACK);
        labelFName.setFont(new Font("Times New Roman", Font.BOLD, 20));
        labelFName.setBounds(50,150,400,40);
        add(labelFName);

        textFName=new JTextField(15);
        textFName.setBounds(200,150,400,30);
        textFName.setFont(new Font("Times New Roman", Font.BOLD, 15));
        add(textFName);

        //Mother's Name
        labelMName=new JLabel("Mother's Name:");
        labelMName.setForeground(Color.BLACK);
        labelMName.setFont(new Font("Times New Roman", Font.BOLD, 20));
        labelMName.setBounds(50,200,400,40);
        add(labelMName);

        textMName=new JTextField(15);
        textMName.setBounds(200,200,400,30);
        textMName.setFont(new Font("Times New Roman", Font.BOLD, 15));
        add(textMName);

        //Gender
        labelG=new JLabel("Gender:");
        labelG.setForeground(Color.BLACK);
        labelG.setFont(new Font("Times New Roman", Font.BOLD, 20));
        labelG.setBounds(50,250,400,40);
        add(labelG);

        r1=new JRadioButton("Male");
        r1.setBounds(200,250,100,30);
        r1.setFont(new Font("Times New Roman", Font.BOLD, 15));
        add(r1);

        r2=new JRadioButton("Female");
        r2.setBounds(300,250,100,30);
        r2.setFont(new Font("Times New Roman", Font.BOLD, 15));
        add(r2);

        ButtonGroup buttonGroup=new ButtonGroup();
        buttonGroup.add(r1);
        buttonGroup.add(r2);

        //Email
        labelEmail=new JLabel("Email:");
        labelEmail.setForeground(Color.BLACK);
        labelEmail.setFont(new Font("Times New Roman", Font.BOLD, 20));
        labelEmail.setBounds(50,300,400,40);
        add(labelEmail);

        textEmail=new JTextField(15);
        textEmail.setBounds(200,300,400,30);
        textEmail.setFont(new Font("Times New Roman", Font.BOLD, 15));
        add(textEmail);


        //NID
        labelNID=new JLabel("NID Number:");
        labelNID.setForeground(Color.BLACK);
        labelNID.setFont(new Font("Times New Roman", Font.BOLD, 20));
        labelNID.setBounds(50,350,400,40);
        add(labelNID);

        textNID=new JTextField(15);
        textNID.setBounds(200,350,400,30);
        textNID.setFont(new Font("Times New Roman", Font.BOLD, 15));
        add(textNID);


        //submit button
        submitButton=new JButton("Next");
        submitButton.setBounds(400,400,100,30);
        submitButton.addActionListener(this);
        add(submitButton);

        //back button
        backButton=new JButton("Cancel");
        backButton.setBounds(200,400,100,30);
        backButton.addActionListener(this);
        add(backButton);

        //form
        getContentPane().setBackground(Color.lightGray);
        setLayout(null);
        setSize(900,500);
        setLocation(400,200);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){
        try{
            if(e.getSource()==submitButton){
                String name=textName.getText();
                String FName=textFName.getText();
                String MName=textMName.getText();
                String Email=textEmail.getText();
                String NID=textNID.getText();
                String gender= r1.isSelected() ? "Male" : (r2.isSelected()?"Female" :"");

                if(name.isEmpty()||FName.isEmpty()||MName.isEmpty()||Email.isEmpty()||NID.isEmpty()||gender.isEmpty()){
                    JOptionPane.showMessageDialog(null,"Please fill all the fields");
                }else{
                    setVisible(false);
                    new setIdPass(name,FName,gender,MName,Email,NID);
                }
            }
            else if(e.getSource()==backButton){
                setVisible(false);
                new login().setVisible(true);
            }

        }catch(Exception ex){
            ex.printStackTrace();
        }
    }

    public static void main(){

        new Registration();
    }
}
