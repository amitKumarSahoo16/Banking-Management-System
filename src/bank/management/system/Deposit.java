
package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class Deposit extends JFrame implements ActionListener{
    JTextField depField;
    JButton dep,bck;
     JLabel tex;
     String pinnumber;
    Deposit(String pinnumber){
        this.pinnumber=pinnumber;
        
        
        
      ImageIcon i1=new ImageIcon (ClassLoader.getSystemResource("icon/sec.png"));
      Image i2 =i1.getImage().getScaledInstance(800, 800, Image.SCALE_DEFAULT);
      ImageIcon i3=new ImageIcon(i2);
      JLabel label= new JLabel(i3);
      label.setBounds(0, 0, 800, 800);
      add(label);
      
    tex= new JLabel("Please Enter the Amount to Deposit...");
    tex.setFont(new Font("osward" ,Font.BOLD,15));
    tex.setBounds(160, 310, 400, 15);
    tex.setForeground(Color.white);
    label.add(tex);
    
     depField=new JTextField();
     depField.setBounds(175,350,250,30);
     depField.setFont(new Font("arial",Font.BOLD,18));
     label.add(depField);
     
     dep=new JButton("Deposit");
     dep.setBounds(350,460,100,25);
    dep.addActionListener(this);
    label. add(dep);
    
     bck=new JButton("Back");
     bck.setBounds(350,490,100,25);
     bck.addActionListener(this);
    label. add(bck);
        
   setSize(810,870);
   setLocation(350,30);
   setTitle("Deposit Page");
   setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()== dep){
            String number=depField.getText();
            Date date =new Date();
            if(number.equals("")){
                JOptionPane.showMessageDialog(null,"Please Enter Your Aoumt");
            }else {
                try{
                conn con =new conn();
                String query="insert into bank values('"+pinnumber+"','"+date+"','Deposit','"+number+"')";
                con.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null,"Rs "+number+" Deposited Succesfully");
                setVisible(false);
                new Transaction(pinnumber).setVisible(true);
                }catch(Exception e){
                    System.out.println(e);
                }
            }
        }else if(ae.getSource()== bck){
             setVisible(false);
            new Transaction(pinnumber).setVisible(true);
        }
    }
    
        public static void main(String args[]){
        new Deposit("");
    }
}
