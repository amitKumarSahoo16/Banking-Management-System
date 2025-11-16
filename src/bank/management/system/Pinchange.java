
package bank.management.system;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Pinchange extends JFrame implements ActionListener{
    JLabel tex,pintex, repintex;
    JTextField pinField;
    JPasswordField repinField;
    String pinnumber;
    JButton change,bck;
    Pinchange(String pinnumber){
        this.pinnumber=pinnumber;
        
        
     ImageIcon i1=new ImageIcon (ClassLoader.getSystemResource("icon/sec.png"));
      Image i2 =i1.getImage().getScaledInstance(800, 800, Image.SCALE_DEFAULT);
      ImageIcon i3=new ImageIcon(i2);
      JLabel label= new JLabel(i3);
      label.setBounds(0, 0, 800, 800);
      add(label);
      
    tex= new JLabel("Change ATM PIN ");
    tex.setFont(new Font("osward" ,Font.BOLD,15));
    tex.setBounds(230, 310, 400, 15);
    tex.setForeground(Color.white);
    label.add(tex);
    
    pintex= new JLabel("New PIN: ");
    pintex.setFont(new Font("osward" ,Font.BOLD,15));
    pintex.setBounds(170, 395, 150, 15);
    pintex.setForeground(Color.white);
    label.add(pintex);
    
    pinField=new JTextField();
    pinField.setBounds(300,390,150,30);
    pinField.setFont(new Font("arial",Font.BOLD,18));
     label.add(pinField);
    
     repintex= new JLabel("Re-Enter PIN: ");
     repintex.setFont(new Font("osward" ,Font.BOLD,15));
     repintex.setBounds(170, 435, 150, 15);
     repintex.setForeground(Color.white);
    label.add( repintex);
    
   repinField=new JPasswordField ();
    repinField.setBounds(300,430,150,30);
   repinField.setFont(new Font("arial",Font.BOLD,18));
   label.add(repinField);
   
    change=new JButton("Change");
     change.setBounds(360,480,100,25);
    change.addActionListener(this);
    label. add(change);
    
     bck=new JButton("Back");
     bck.setBounds(360,515,100,25);
     bck.addActionListener(this);
    label. add(bck);
        
   setSize(810,870);
   setLocation(350,30);
   setUndecorated(true);
   setTitle("Withdrawl Page");
   setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==change){
        try{
            String npin= pinField.getText();
            String rpin=repinField.getText();
            if(!npin.equals(rpin)){
                 JOptionPane.showMessageDialog(null,"Pin doesn't match.");
                 return;
            }
             if(npin.equals("")){
                 JOptionPane.showMessageDialog(null,"Please Enter New Pin.");
                  return;
            }
              if(rpin.equals("")){
                JOptionPane.showMessageDialog(null,"Please Re-Enter New Pin.");
                 return;
            }
              conn c=new conn();
              String query1="Update bank set pin='"+rpin+"'where pin='"+pinnumber+"'";
              String query2="Update login set ATM_PIN='"+rpin+"'where ATM_PIN='"+pinnumber+"'";
              String query3="Update signupthree set ATM_PIN='"+rpin+"'where ATM_PIN='"+pinnumber+"'";
              
              c.s.execute(query1);
               c.s.execute(query2);
                c.s.execute(query3);
                
                JOptionPane.showMessageDialog(null,"Pin Changed Successfully.");
                  setVisible(false);
                new Transaction(pinnumber).setVisible(true);
        }catch(Exception e){
            System.out.println(e);
        }
        }else{
                setVisible(false);
                new Transaction(pinnumber).setVisible(true);
        }
    }
    public static void main(String args[]){
        new Pinchange("").setVisible(true);
    }
}
