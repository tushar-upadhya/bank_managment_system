package bank.managment.system;


import javax.swing.*;
import java.awt.*;

public class LogIn extends JFrame {
    JLabel welcomeLabel, cardLabel, pinLabel;
    JTextField textField;
    JPasswordField passwordField;

    LogIn(){
        super("Bank Management System");

//      IMAGE
        ImageIcon bankImage = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image getBankImage = bankImage.getImage().getScaledInstance(100,100, Image.SCALE_DEFAULT);
        ImageIcon icon_BankImage = new ImageIcon(getBankImage);
        JLabel jLabel_bankImage =  new JLabel(icon_BankImage);
        jLabel_bankImage.setBounds(350,10,100,100);
        add(jLabel_bankImage);

//      CARD IMAGE
        ImageIcon cardImage = new ImageIcon(ClassLoader.getSystemResource("icon/card.png"));
        Image getCardImage = cardImage.getImage().getScaledInstance(100,100, Image.SCALE_DEFAULT);
        ImageIcon iconCardImage = new ImageIcon(getCardImage);
        JLabel jLabelCardImage =  new JLabel(iconCardImage);
        jLabelCardImage.setBounds(630,350,100,100);
        add(jLabelCardImage);


//      LABEL
        welcomeLabel = new JLabel("Welcome to Bank Management System");
        welcomeLabel.setForeground(Color.white);
        welcomeLabel.setFont(new Font("Times New Roman",Font.BOLD,25));
        welcomeLabel.setBounds(230,125,450,40);
        add(welcomeLabel);

//        CARD NO
        cardLabel = new JLabel("Card No: ");
        cardLabel.setFont(new Font("Ralway", Font.BOLD, 28));
        cardLabel.setForeground(Color.white);
        cardLabel.setBounds(150,190,375,30);
        add(cardLabel);

//        text-field
        textField = new JTextField(15);
        textField.setBounds(325,190,230,30);
        textField.setFont(new Font("Arial", Font.BOLD, 14));
        add(textField);

//        password-field
        passwordField = new JPasswordField(15);
        passwordField.setBounds(325,250,230,30);
        passwordField.setFont(new Font("Arial", Font.BOLD, 14));
        add(passwordField);

//        PIN
        pinLabel = new JLabel("PIN No: ");
        pinLabel.setFont(new Font("Ralway", Font.BOLD, 28));
        pinLabel.setForeground(Color.white);
        pinLabel.setBounds(150,250,375,30);
        add(pinLabel);

//      BACK-GROUND IMAGE
        ImageIcon backGroundImage = new ImageIcon(ClassLoader.getSystemResource("icon/backbg.png"));
        Image getBackGroundImage = backGroundImage.getImage().getScaledInstance(850,480, Image.SCALE_DEFAULT);
        ImageIcon iconBackGround = new ImageIcon(getBackGroundImage);
        JLabel JLabelBackGround =  new JLabel(iconBackGround);
        JLabelBackGround.setBounds(0,0,850,480);
        add(JLabelBackGround);

        setLayout(null);

        setSize(850, 480);
        setLocation(400,200);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new LogIn();
    }
}
