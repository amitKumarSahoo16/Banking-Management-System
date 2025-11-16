
package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.util.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;

public class SignupOne  extends JFrame implements ActionListener {
    
    long random;
    JTextField  nameField,fnameField,emailField,addField, cityField, pinField,stateField;
    JButton next;
    JRadioButton male,female,yes,no;
    JDateChooser date;
    
    SignupOne(){
        
     Random ran =new Random();
     random=Math.abs((ran.nextLong()%9000L) +1000L);
     
      setLayout(null);
      
      ImageIcon i1=new ImageIcon (ClassLoader.getSystemResource("icon/Bank.png"));
      Image i2 =i1.getImage().getScaledInstance(60, 60, Image.SCALE_DEFAULT);
      ImageIcon i3=new ImageIcon(i2);
      JLabel label= new JLabel(i3);
      label.setBounds(100, 50, 60, 60);
      add(label);
      
     JLabel fromno= new JLabel("Application From No."+random);
    fromno.setFont(new Font("osward" ,Font.BOLD,38));
    fromno.setBounds(200, 50, 700, 50);
     add(fromno);
     
     JLabel plsdel= new JLabel("Page No 1:Personal Details");
    plsdel.setFont(new Font("osward" ,Font.BOLD,18));
    plsdel.setBounds(300, 100, 300, 30);
     add(plsdel);
     
      JLabel name=new JLabel("Name:");
      name.setFont(new Font("raleway" ,Font.BOLD,18));
      name.setBounds(150,180,100,30);
      add(name);
      
      nameField=new JTextField();
      nameField.setBounds(280,180,300,30);
      nameField.setFont(new Font("arial",Font.BOLD,18));
       add( nameField);
       
        JLabel fname=new JLabel("Father's name:");
      fname.setFont(new Font("raleway" ,Font.BOLD,18));
      fname.setBounds(150,220,150,30);
      add(fname);
      
       fnameField=new JTextField();
      fnameField.setBounds(280,220,300,30);
      fnameField.setFont(new Font("arial",Font.BOLD,18));
       add( fnameField);
       
        JLabel dob=new JLabel("DOB:");
      dob.setFont(new Font("raleway" ,Font.BOLD,18));
      dob.setBounds(150,260,100,30);
      add(dob);
      
     date=new JDateChooser();
    date.setBounds(280,260,300,30);
    date.setForeground(Color.black);
    add(date);
       
       JLabel gender=new JLabel("Gender:");
      gender.setFont(new Font("raleway" ,Font.BOLD,18));
      gender.setBounds(150,300,100,30);
      add(gender);
      
       male = new JRadioButton("Male");
      male .setBounds(280,300,60,30);
      male.setBackground(Color.white);
      add(male );
       
       female = new JRadioButton("Female");
      female .setBounds(350,300,100,30);
      female.setBackground(Color.white);
      add(female );
      
      ButtonGroup gendergrp=new ButtonGroup();
      gendergrp.add(male);
      gendergrp.add(female);
       
       
       JLabel email=new JLabel("Gmail:");
      email.setFont(new Font("raleway" ,Font.BOLD,18));
      email.setBounds(150,340,100,30);
      add(email);
      
          emailField=new JTextField();
      emailField.setBounds(280,340,300,30);
      emailField.setFont(new Font("arial",Font.BOLD,18));
       add( emailField);
       
      JLabel mrg=new JLabel("Marital Status:");
     mrg.setFont(new Font("raleway" ,Font.BOLD,18));
      mrg.setBounds(150,380,150,30);
      add(mrg);
      
       yes = new JRadioButton("Married");
     yes .setBounds(280,380,100,30);
      yes.setBackground(Color.white);
      add(yes );
       
       no = new JRadioButton("Unmarried");
      no .setBounds(400,380,100,30);
      no.setBackground(Color.white);
      add(no );
      
      ButtonGroup Mrg=new ButtonGroup();
      Mrg.add(yes);
      Mrg.add(no);
      
     JLabel add=new JLabel("Address:");
      add.setFont(new Font("raleway" ,Font.BOLD,18));
    add.setBounds(150,420,150,30);
      add( add);
      
          addField=new JTextField();
      addField.setBounds(280,420,300,30);
     addField.setFont(new Font("arial",Font.BOLD,18));
       add( addField);
       
     JLabel city=new JLabel("City:");
     city.setFont(new Font("raleway" ,Font.BOLD,18));
    city.setBounds(150,460,150,30);
    add( city);
      
          cityField=new JTextField();
     cityField.setBounds(280,460,300,30);
     cityField.setFont(new Font("arial",Font.BOLD,18));
       add( cityField);
       
    JLabel pin=new JLabel("Pincode:");
    pin.setFont(new Font("raleway" ,Font.BOLD,18));
    pin.setBounds(150,500,150,30);
    add( pin);
      
      pinField=new JTextField();
     pinField.setBounds(280,500,300,30);
    pinField.setFont(new Font("arial",Font.BOLD,18));
     add( pinField);
     
    JLabel state=new JLabel("State:");
    state.setFont(new Font("raleway" ,Font.BOLD,18));
    state.setBounds(150,540,150,30);
    add( state);
      
      stateField=new JTextField();
     stateField.setBounds(280,540,300,30);
    stateField.setFont(new Font("arial",Font.BOLD,18));
     add( stateField);
     
     
         next=new JButton("Next");
        next.setBounds(480,600,100,30);
       next.setBackground(Color.black);
       next.setForeground(Color.white);
       next.addActionListener(this);
        add(next);
      
     getContentPane().setBackground(Color.white);
      
    setSize(850,720);
    setVisible(true);
    setLocation(350,80);
   setTitle("Page No 1:Personal Details");
}
    
     public void actionPerformed(ActionEvent ae){
        
        String fromno= "" +random;//long to string
        String name= nameField.getText();
        String fname=fnameField.getText();
        String dob= ((JTextField) date.getDateEditor().getUiComponent()).getText();
        String gender=null;
            if(male.isSelected()){
                gender="Male";
            }else if(female.isSelected()){
                gender="Female";
     }
        String email= emailField.getText();
        String mrg=null;
            if(yes.isSelected()){
                mrg="Married";
            }else if(no.isSelected()){
                mrg="Unmarried";
     }
        String  add= addField.getText();
        String  city=  cityField.getText();
        String pin=pinField.getText();
        String state=stateField.getText();
        
        try{
            if(name.equals("")){
                JOptionPane.showMessageDialog(null,"All Field are Required");
            }else{
                conn c =new conn();  
                        String query ="insert into signup values('"+fromno+"','"+name+"','"+fname+"','"+dob+"','"+gender+"','"+email+"','"+mrg+"','"+add+"','"+city+"','"+pin+"','"+state+"')"; 
                c.s.executeUpdate(query);
                
                 setVisible(false);
                new SignupTwo(fromno).setVisible(true);
            }
            
        }catch(Exception e){
            System.out.println(e);
        }
    }
    
    public static void main (String args[]){
    new SignupOne();
}
}




