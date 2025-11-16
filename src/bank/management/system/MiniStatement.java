
package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class MiniStatement extends JFrame{
    String pinnumber;
    MiniStatement(String pinnumber){
        this.pinnumber=pinnumber;
        
        JLabel mini=new JLabel();
        add(mini);
        
        JLabel balance=new JLabel();
        balance.setBounds(50, 300, 400, 200);
        add(balance);
        
     JLabel bank= new JLabel("State Bank Of India");
    bank.setFont(new Font("System" ,Font.BOLD,18));
    bank.setBounds(120, 50, 400, 20);
    add(bank);
    
    JLabel card= new JLabel();
    card.setFont(new Font("raleway" ,Font.BOLD,18));
   card.setBounds(80, 100, 400, 20);
    add(card);
       
     try{
        conn c=new conn();
        ResultSet rs =c.s.executeQuery("Select * from bank where pin='"+pinnumber+"'");
        while(rs.next()){
            card.setText("Card Number: "+rs.getString("Card_Number").substring(0,4)+"-XXX-XXX-"+rs.getString("Card_Number").substring(12));
        }
    }catch(Exception e){
        System.out.println(e);
    }
         try{
         int bal=0;
        conn c=new conn();
        ResultSet rs =c.s.executeQuery("Select * from bank where pin='"+pinnumber+"'");
        while(rs.next()){
            mini.setText(mini.getText()+"<html>"+rs.getString("date")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+rs.getString("type")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+rs.getString("amount")+"<br><br><html>");
            
            if(rs.getString("type").equals("Deposit")){
                        bal += Integer.parseInt(rs.getString("amount"));
                    }else{
                        bal -= Integer.parseInt(rs.getString("amount"));
                    }
        }
         balance.setText("Your Current Bank Balance $Rs = "+bal); 
    }catch(Exception e){
        System.out.println(e);
    }
     mini.setBounds(50, 40, 400, 400);
        
   setSize(450,600);
   setLocation(450,50);
   setLayout(null); 
   setTitle("Mini Statement");
   getContentPane().setBackground(Color.WHITE);
   setVisible(true);
        
    }
    
    public static void main(String agrs[]){
        new MiniStatement("");
    }
}
