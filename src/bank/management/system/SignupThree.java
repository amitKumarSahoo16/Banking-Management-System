
package bank.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.*;


public class SignupThree extends JFrame implements ActionListener {
    
    JRadioButton sav,fix,cur,rec;
    JCheckBox c1,c2,c3,c4,c5,c6,t1;
    JButton submit,cancel;
    String fromno;
    SignupThree(String fromno){
        this.fromno=fromno;
        
      setLayout(null);
        
      ImageIcon i1=new ImageIcon (ClassLoader.getSystemResource("icon/Bank.png"));
      Image i2 =i1.getImage().getScaledInstance(60, 60, Image.SCALE_DEFAULT);
      ImageIcon i3=new ImageIcon(i2);
      JLabel label= new JLabel(i3);
      label.setBounds(150, 50, 60, 60);
      add(label); 
        
    JLabel bnkdel= new JLabel("Page No 3: Account Details");
    bnkdel.setFont(new Font("osward" ,Font.BOLD,28));
    bnkdel.setBounds(250, 70, 400, 50);
     add(bnkdel);
     
     JLabel type=new JLabel("Account Type:");
     type.setFont(new Font("raleway" ,Font.BOLD,18));
     type.setBounds(100,150,150,30);
      add(type);
      
     sav = new JRadioButton("Saving Account");
     sav .setBounds(150,190,150,30);
     sav.setBackground(Color.white);
      add( sav );
       
      fix = new JRadioButton("Fixed Account");
      fix .setBounds(350,190,150,30);
      fix.setBackground(Color.white);
      add( fix);
      
      cur = new JRadioButton("Current Acount");
      cur .setBounds(150,230,150,30);
      cur.setBackground(Color.white);
      add( cur );
       
      rec = new JRadioButton("Recurring Deposit Account");
      rec .setBounds(350,230,250,30);
      rec.setBackground(Color.white);
      add( rec);
      
      ButtonGroup typgrp=new ButtonGroup();
      typgrp.add(sav);
      typgrp.add(fix);
      typgrp.add(cur);
      typgrp.add(rec);
      
     JLabel card=new JLabel("Card Number:");
     card.setFont(new Font("raleway" ,Font.BOLD,18));
     card.setBounds(100,270,150,30);
      add(card);
      
     JLabel tex=new JLabel("(Your 16-digit card number)");
     tex.setFont(new Font("raleway" ,Font.BOLD,10));
     tex.setBounds(100,300,250,15);
      add(tex);
      
     JLabel num=new JLabel("XXXX-XXXX-XXXX-2044");
     num.setFont(new Font("raleway" ,Font.BOLD,18));
     num.setBounds(300,270,250,30);
     add(num);
     
     JLabel numtex=new JLabel("It would be apper on ATM card,cheque Book or Statement");
     numtex.setFont(new Font("raleway" ,Font.BOLD,10));
     numtex.setBounds(300,300,350,15);
      add(numtex);
      
      JLabel pin=new JLabel("ATM Pin:");
     pin.setFont(new Font("raleway" ,Font.BOLD,18));
     pin.setBounds(100,340,150,30);
      add(pin);
      
     JLabel pinnum=new JLabel("XXXX");
     pinnum.setFont(new Font("raleway" ,Font.BOLD,18));
     pinnum.setBounds(300,340,150,30);
     add(pinnum);
     
     JLabel pintex=new JLabel("(Your 4-Digit Password)");
     pintex.setFont(new Font("raleway" ,Font.BOLD,10));
     pintex.setBounds(100,370,250,15);
     add(pintex);
     
     JLabel sev=new JLabel("Services Required:");
    sev.setFont(new Font("raleway" ,Font.BOLD,18));
     sev.setBounds(100,410,250,30);
      add(sev);
      
      c1 = new JCheckBox("ATM Card");
      c1 .setBounds(150,450,100,30);
      c1.setBackground(Color.white);
      add( c1);
      
      c2 = new JCheckBox("Internet Banking");
      c2 .setBounds(350,450,150,30);
      c2.setBackground(Color.white);
      add( c2);
      
      c3 = new JCheckBox("Mobile Banking");
      c3 .setBounds(150,480,150,30);
      c3.setBackground(Color.white);
      add( c3);
      
      
      c4 = new JCheckBox("EMAIL Alert");
      c4 .setBounds(350,480,150,30);
      c4.setBackground(Color.white);
      add( c4);
      
      
      c5 = new JCheckBox("Cheque Book");
      c5 .setBounds(150,510,150,30);
      c5.setBackground(Color.white);
      add( c5);
      
      
      c6 = new JCheckBox("E-Statement");
      c6 .setBounds(350,510,150,30);
      c6.setBackground(Color.white);
      add( c6);
      
      t1 = new JCheckBox("I hereby declares that above entered details correct to the best of my Knownlege");
      t1 .setBounds(100,600,500,10);
      t1.setBackground(Color.white);
      add(t1);
      
     submit=new JButton("Submit");
     submit.setBounds(400,640,100,30);
     submit.setBackground(Color.black);
     submit.setForeground(Color.white);
     submit.addActionListener(this);
      add(submit);
      
     cancel=new JButton("Cancel");
     cancel.setBounds(550,640,100,30);
     cancel.setBackground(Color.black);
     cancel.setForeground(Color.white);
     cancel.addActionListener(this);
      add(cancel);
          
     
    setSize(780,780);
    setVisible(true);
    setLocation(350,20);
    setTitle("Page No 3:Account Details");
    getContentPane().setBackground(Color.WHITE);
    }
    
    public void actionPerformed(ActionEvent ae){
         
         if (ae.getSource()== submit){
             String accType=null;
            if(sav.isSelected()){
                accType="Saving Account";
            }else if(fix.isSelected()){
                accType="Fixed Account";
            }else if(cur.isSelected()){
                accType="Current Account";
            }else if(rec.isSelected()){
                accType="Recurring Deposit Account"; 
            }
            Random random =new Random();
            String cardnumber=""+Math.abs((random.nextLong()%90000000L)+8320440000000000L);
            String pinnumber=""+Math.abs((random.nextLong()%9000L)+1000L);
            
            String facility="";
            if(c1.isSelected()){
                facility=facility+" ATM Card";
            }else if(c2.isSelected()){
                facility=facility+" Internet Banking";
            }else if(c3.isSelected()){
                facility=facility+" Mobile Banking";
            }else if(c4.isSelected()){
                facility=facility+" EMAIL Alert";
            }else if(c5.isSelected()){
                facility=facility+" Cheque Book";
            }else if(c6.isSelected()){
                facility=facility+" E-Statement";
            }
            
                    try{
            if(accType.equals("")){
                JOptionPane.showMessageDialog(null,"Please Select Account Type");
            }else{
                conn c =new conn();  
                        String query1 ="insert into signupthree values('"+fromno+"','"+accType+"','"+cardnumber+"','"+pinnumber+"','"+facility+"')"; 
                        String query2 ="insert into login values('"+fromno+"','"+cardnumber+"','"+pinnumber+"')"; 
                c.s.executeUpdate(query1);
                 c.s.executeUpdate(query2);
               
                JOptionPane.showMessageDialog(null,"Card Number: "+cardnumber+"\n PIN: "+pinnumber);
                    setVisible(false);
                    new Deposit(pinnumber).setVisible(true);
            }
        }catch(Exception e){
            System.out.println(e);
        }
                    
        }else if(ae.getSource()==cancel){
            setVisible(false);
            new Login().setVisible(true);
        }
    }
    
    public static void main (String args[]){
        new SignupThree("");
    }
}
