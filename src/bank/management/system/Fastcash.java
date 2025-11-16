
package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;

public class Fastcash extends JFrame implements ActionListener{
    
    
    JButton d1,d2,d3,d4,d5,d6,d7;
    String pinnumber;
   Fastcash(String pinnumber){
       this.pinnumber=pinnumber;
     setLayout(null); 
     
     
      ImageIcon i1=new ImageIcon (ClassLoader.getSystemResource("icon/sec.png"));
      Image i2 =i1.getImage().getScaledInstance(800, 800, Image.SCALE_DEFAULT);
      ImageIcon i3=new ImageIcon(i2);
      JLabel label= new JLabel(i3);
      label.setBounds(0, 0, 800, 800);
      add(label);
      
    JLabel tex= new JLabel("Please Select Your Withdrawl Amount...");
    tex.setFont(new Font("osward" ,Font.BOLD,12));
    tex.setBounds(180, 290, 400, 15);
    tex.setForeground(Color.white);
    label.add(tex);
    
     d1=new JButton("Rs 100");
     d1.setBounds(145,405,100,25);
     d1.setBackground(Color.white);
     d1.addActionListener(this);
    label. add(d1);
    
     d2=new JButton("Rs 500");
     d2.setBounds(145,435,100,25);
     d2.setBackground(Color.white);
     d2.addActionListener(this);
    label. add(d2);
    
     d3=new JButton("Rs 1000");
     d3.setBounds(145,465,100,25);
     d3.setBackground(Color.white);
     d3.addActionListener(this);
    label. add(d3);
    
    
     d4=new JButton("Rs 2000");
     d4.setBounds(330,435,130,25);
     d4.setBackground(Color.white);
    d4.addActionListener(this);
    label. add(d4);
    
    
     d5=new JButton("Rs 5000");
     d5.setBounds(330,405,130,25);
     d5.setBackground(Color.white);
     d5.addActionListener(this);
    label. add(d5);
    
    
     d6=new JButton("Rs 10,000");
     d6.setBounds(330,465,130,25);
     d6.setBackground(Color.white);
    d6.addActionListener(this);
    label. add(d6);
    
    
     d7=new JButton("Back");
     d7.setBounds(330,495,130,25);
     d7.setBackground(Color.white);
     d7.addActionListener(this);
    label. add(d7);
        
        
    setSize(810,870);
    setUndecorated(true);
    setLocation(350,30);
    setTitle("Fast Cash page");
    getContentPane().setBackground(Color.WHITE);
     setVisible(true);
    }
    
     public void actionPerformed(ActionEvent ae){
         
    if (ae.getSource()==d7){
            setVisible(false);
            new Transaction(pinnumber).setVisible(true);
        }else {
            String amount=((JButton)ae.getSource()).getText().substring(3);//Rs 500 => 500
            conn c =new conn();
            try{
                ResultSet rs =c.s.executeQuery("Select * from bank where pin='"+pinnumber+"'");
                int balance=0;
                while(rs.next()){
                    if(rs.getString("type").equals("Deposit")){
                        balance += Integer.parseInt(rs.getString("amount"));
                    }else{
                        balance -= Integer.parseInt(rs.getString("amount"));
                    }
                }
                if(ae.getSource() != d7 && balance < Integer.parseInt(amount)){
                    JOptionPane.showMessageDialog(null,"Insufficent Balance");
                    return;
                }
                Date date =new Date();
                String query="insert into bank values('"+pinnumber+"','"+date+"','withdarwl','"+amount+"')";
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null,"Rs "+amount+" Debited Successfully");
                 setVisible(false);
                new Transaction(pinnumber).setVisible(true);
            } catch(Exception e){
              System.out.println(e);
            }
        }
        
    }
    
    public static void main(String args[]){
        new Fastcash("");
    }
    
}
