
package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class Withdraw extends JFrame implements ActionListener{
    JTextField witField;
    JButton wit,bck;
     JLabel tex;
     String pinnumber;
   Withdraw(String pinnumber){
        this.pinnumber=pinnumber;
        
        
        
      ImageIcon i1=new ImageIcon (ClassLoader.getSystemResource("icon/sec.png"));
      Image i2 =i1.getImage().getScaledInstance(800, 800, Image.SCALE_DEFAULT);
      ImageIcon i3=new ImageIcon(i2);
      JLabel label= new JLabel(i3);
      label.setBounds(0, 0, 800, 800);
      add(label);
      
    tex= new JLabel("Please Enter the Amount to Withdraw...");
    tex.setFont(new Font("osward" ,Font.BOLD,15));
    tex.setBounds(160, 310, 400, 15);
    tex.setForeground(Color.white);
    label.add(tex);
    
    witField=new JTextField();
    witField.setBounds(175,350,250,30);
     witField.setFont(new Font("arial",Font.BOLD,18));
     label.add(witField);
     
     wit=new JButton("Withdraw");
     wit.setBounds(350,460,100,25);
    wit.addActionListener(this);
    label. add(wit);
    
     bck=new JButton("Back");
     bck.setBounds(350,490,100,25);
     bck.addActionListener(this);
    label. add(bck);
        
   setSize(810,870);
   setLocation(350,30);
   setTitle("Withdrawl Page");
   setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()== wit){
            String number=witField.getText();
            Date date =new Date();
            if(number.equals("")){
                JOptionPane.showMessageDialog(null,"Please Enter Your Aoumt to Withdrawl");
            }else {
                try{
                conn con =new conn();
                String query="insert into bank values('"+pinnumber+"','"+date+"','Withdrawl','"+number+"')";
                con.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null,"Rs "+number+" Withdrawl Succesfully");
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
        new Withdraw("");
    }
}
