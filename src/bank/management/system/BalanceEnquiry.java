
package bank.management.system;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import javax.swing.*;

public class BalanceEnquiry extends JFrame implements ActionListener{
    String pinnumber;
    JButton bck;
    BalanceEnquiry(String pinnumber) {
       this.pinnumber=pinnumber;
        
        
      ImageIcon i1=new ImageIcon (ClassLoader.getSystemResource("icon/sec.png"));
      Image i2 =i1.getImage().getScaledInstance(800, 800, Image.SCALE_DEFAULT);
      ImageIcon i3=new ImageIcon(i2);
      JLabel label= new JLabel(i3);
      label.setBounds(0, 0, 800, 800);
      add(label);
      
        conn c =new conn();
        int balance=0;
       try{
              
                ResultSet rs =c.s.executeQuery("Select * from bank where pin='"+pinnumber+"'");
              
                while(rs.next()){
                    if(rs.getString("type").equals("Deposit")){
                        balance += Integer.parseInt(rs.getString("amount"));
                    }else{
                        balance -= Integer.parseInt(rs.getString("amount"));
                    }
                }
       }catch(Exception e){
            System.out.println(e);
        }
       
    JLabel tex= new JLabel("Your Current Bank Balance $Rs=  "+balance);
    tex.setFont(new Font("System" ,Font.BOLD,13));
    tex.setBounds(150, 330, 400, 15);
    tex.setForeground(Color.white);
    label.add(tex);
      
      
     bck=new JButton("Back");
     bck.setBounds(360,515,100,25);
     bck.addActionListener(this);
    label. add(bck);
        
   setSize(810,870);
   setLocation(350,30);
   setUndecorated(true);
   setVisible(true);
    }
    
      public void actionPerformed(ActionEvent ae){
                setVisible(false);
                new Transaction(pinnumber).setVisible(true);
      }
    
    public static void main (String args[]){
        new BalanceEnquiry(" ");
    }
    
}
