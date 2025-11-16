
package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class Transaction extends JFrame implements ActionListener{
    
    
    JButton d1,d2,d3,d4,d5,d6,d7;
    String pinnumber;
    Transaction(String pinnumber){
       this.pinnumber=pinnumber;
     setLayout(null); 
     
     
      ImageIcon i1=new ImageIcon (ClassLoader.getSystemResource("icon/sec.png"));
      Image i2 =i1.getImage().getScaledInstance(800, 800, Image.SCALE_DEFAULT);
      ImageIcon i3=new ImageIcon(i2);
      JLabel label= new JLabel(i3);
      label.setBounds(0, 0, 800, 800);
      add(label);
      
    JLabel tex= new JLabel("Please Select Your Transaction...");
    tex.setFont(new Font("osward" ,Font.BOLD,14));
    tex.setBounds(180, 290, 400, 15);
    tex.setForeground(Color.white);
    label.add(tex);
    
     d1=new JButton("Deposit");
     d1.setBounds(145,405,100,25);
     d1.setBackground(Color.white);
     d1.addActionListener(this);
    label. add(d1);
    
     d2=new JButton("Fast Cash");
     d2.setBounds(145,435,100,25);
     d2.setBackground(Color.white);
     d2.addActionListener(this);
    label. add(d2);
    
     d3=new JButton("Pin Change");
     d3.setBounds(145,465,100,25);
     d3.setBackground(Color.white);
     d3.addActionListener(this);
    label. add(d3);
    
    
     d4=new JButton("Cash Withdrawl");
     d4.setBounds(330,435,130,25);
     d4.setBackground(Color.white);
    d4.addActionListener(this);
    label. add(d4);
    
    
     d5=new JButton("Mini Statement");
     d5.setBounds(330,405,130,25);
     d5.setBackground(Color.white);
     d5.addActionListener(this);
    label. add(d5);
    
    
     d6=new JButton("Balance Enquiry");
     d6.setBounds(330,465,130,25);
     d6.setBackground(Color.white);
    d6.addActionListener(this);
    label. add(d6);
    
    
     d7=new JButton("EXIT");
     d7.setBounds(330,495,130,25);
     d7.setBackground(Color.white);
     d7.addActionListener(this);
    label. add(d7);
        
        
    setSize(810,870);
    setUndecorated(true);
    setLocation(350,30);
    setTitle("Transaction Page");
    getContentPane().setBackground(Color.WHITE);
     setVisible(true);
    }
    
     public void actionPerformed(ActionEvent ae){
         
    if (ae.getSource()==d7){
            System.exit(0);
        }else if(ae.getSource()==d1){
            setVisible(false);
            new Deposit(pinnumber).setVisible(true);
        }else if(ae.getSource()==d4){
            setVisible(false);
            new Withdraw(pinnumber).setVisible(true);
        }else if(ae.getSource()==d2){
            setVisible(false);
            new Fastcash(pinnumber).setVisible(true);
        }else if(ae.getSource()==d3){
            setVisible(false);
            new Pinchange(pinnumber).setVisible(true);
        }else if(ae.getSource()==d6){
            setVisible(false);
            new BalanceEnquiry(pinnumber).setVisible(true);
        }else if(ae.getSource()==d5){
            
            new MiniStatement(pinnumber).setVisible(true);
        }
        
    }
    
    public static void main(String args[]){
        new Transaction("");
    }
    
}
