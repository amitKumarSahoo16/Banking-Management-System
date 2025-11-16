
package bank.management.system;
 
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {
    
    JButton signin,clear,signup;
    JTextField cardTextField;
    JPasswordField  pinTextField;
    
    Login(){
        setTitle("AUTOMATED TELLER MACHINE");
        
        setLayout(null);
        
        ImageIcon i1=new ImageIcon (ClassLoader.getSystemResource("icon/Bank.png"));
        Image i2 =i1.getImage().getScaledInstance(90, 90, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel label= new JLabel(i3);
        label.setBounds(100, 50, 100, 100);
        add(label);
        
        JLabel text=new JLabel("Welcome to Bank");
        text.setFont(new Font("osward" ,Font.BOLD,38));
        text.setBounds(280,80,400,50);
        add(text);
        
         JLabel cardno=new JLabel("Card No.");
        cardno.setFont(new Font("raleway" ,Font.BOLD,28));
        cardno.setBounds(150,200,150,30);
        add(cardno);
        
       cardTextField=new JTextField();
       cardTextField.setBounds(300,200,300,30);
       cardTextField.setFont(new Font("arial",Font.BOLD,14));
        add(cardTextField);
        
        
        JLabel pin=new JLabel("Pin.");
        pin.setFont(new Font("raleway" ,Font.BOLD,28));
        pin.setBounds(150,280,150,30);
        add(pin);
        
       pinTextField =new JPasswordField();
       pinTextField.setBounds(300,280,300,30);
       pinTextField.setFont(new Font("arial",Font.BOLD,14));
        add(pinTextField);
        
        signin=new JButton("SIGN IN");
        signin.setBounds(330,340,100,30);
        signin.setBackground(Color.black);
        signin.setForeground(Color.white);
        signin.addActionListener(this);
        add(signin);
        
        clear=new JButton("CLEAR");
        clear.setBounds(460,340,100,30);
        clear.setBackground(Color.black);
        clear.setForeground(Color.white);
        clear.addActionListener(this);
        add(clear);
        
       signup=new JButton("SIGNUP");
       signup.setBounds(330,380,230,30);
       signup.setBackground(Color.black);
       signup.setForeground(Color.white);
       signup.addActionListener(this);
        add(signup);
        
        
        
        getContentPane().setBackground(Color.WHITE);
        
        setSize(800,480);
        setLocation (300,200);
        setVisible(true);
        
    }
    
    public void actionPerformed(ActionEvent ae){
        
        if (ae.getSource()==clear){
            cardTextField.setText("");
            pinTextField.setText("");
        }else if(ae.getSource()==signin){
            conn con =new conn();
            String cardnumber= cardTextField.getText();
            String pinnumber= pinTextField.getText();
            String query="Select * from login where Card_Number = '"+cardnumber+"' and ATM_PIN ='"+pinnumber+"'";
            try{
                ResultSet rs=con.s.executeQuery(query);
                if(rs.next()){
                    setVisible(false);
                    new Transaction(pinnumber).setVisible(true);
                }else{
                     JOptionPane.showMessageDialog(null,"No Record Found \nPlease SignUP First...");
                }
            }catch(Exception e){
                System.out.println(e);
            }
        }else if(ae.getSource()==signup){
            setVisible(false);
            new SignupOne().setVisible(true);
        }
        
    }
 
    public static void main (String agrs[]){
        new Login();
    }
      
      
}
