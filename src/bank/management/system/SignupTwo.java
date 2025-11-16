
package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SignupTwo  extends JFrame implements ActionListener  {
    
    JTextField panField, adhrField;
    JButton next;
    JRadioButton yes,no,hap,gay;
    JComboBox Rel ,Cat,Inco,Edu, Occ;
    String fromno;
 
    SignupTwo (String fromno){
        this.fromno=fromno;
        
      setLayout(null);
      
      ImageIcon i1=new ImageIcon (ClassLoader.getSystemResource("icon/Bank.png"));
      Image i2 =i1.getImage().getScaledInstance(60, 60, Image.SCALE_DEFAULT);
      ImageIcon i3=new ImageIcon(i2);
      JLabel label= new JLabel(i3);
      label.setBounds(150, 50, 60, 60);
      add(label);
      
     
     
   JLabel plsdel= new JLabel("Page No 2:Additional Details");
    plsdel.setFont(new Font("osward" ,Font.BOLD,28));
    plsdel.setBounds(250, 70, 400, 50);
     add(plsdel);
     
      JLabel rellgion=new JLabel("Rellgion:");
     rellgion.setFont(new Font("raleway" ,Font.BOLD,18));
     rellgion.setBounds(150,150,150,30);
      add(rellgion);
      
      String rell[]={"Hindu","Sikh","Muslim","Other"};
      Rel =new JComboBox(rell);
      Rel.setBounds(350,150,300,30);
      Rel.setBackground(Color.white);
      add(Rel);
      
      
      JLabel cat=new JLabel("Category:");
      cat.setFont(new Font("raleway" ,Font.BOLD,18));
      cat.setBounds(150,190,150,30);
      add( cat);
      
      String cate []={"General","OBC","SC/ST","Other"};
      Cat =new JComboBox(cate);
      Cat.setBounds(350,190,300,30);
      Cat.setBackground(Color.white);
      add(Cat);
       
        JLabel inco=new JLabel("Income:");
     inco.setFont(new Font("raleway" ,Font.BOLD,18));
     inco.setBounds(150,230,100,30);
      add(inco);
      
      String inc []={"Null","<1,00,000","<5,00,000","upto 10,00,000","Above 10,00,000"};
       Inco =new JComboBox(inc);
       Inco .setBounds(350,230,300,30);
       Inco .setBackground(Color.white);
      add( Inco );
       
      JLabel edu=new JLabel("Education:");
      edu.setFont(new Font("raleway" ,Font.BOLD,18));
      edu.setBounds(150,270,100,30);
      add(edu);
      
      String educ []={"Non-Graduate","Graduate","Post Graduate","Under Graduate"};
       Edu =new JComboBox(educ);
       Edu .setBounds(350,270,300,30);
        Edu .setBackground(Color.white);
      add( Edu);
       
       JLabel occ=new JLabel("Occupation:");
      occ.setFont(new Font("raleway" ,Font.BOLD,18));
      occ.setBounds(150,310,100,30);
      add(occ);
      
      String occu []={"Self-Employmed","Student","House wife","Retired","Other"};
       Occ =new JComboBox(occu);
       Occ  .setBounds(350,310,300,30);
       Occ  .setBackground(Color.white);
      add(Occ);
       
      JLabel pan=new JLabel("PAN Number:");
      pan.setFont(new Font("raleway" ,Font.BOLD,18));
     pan.setBounds(150,350,150,30);
      add( pan);
      
     panField=new JTextField();
      panField.setBounds(350,350,300,30);
      panField.setFont(new Font("arial",Font.BOLD,18));
        add(panField);
       
      
     JLabel adhr=new JLabel("Aadhar Number:");
       adhr.setFont(new Font("raleway" ,Font.BOLD,18));
    adhr.setBounds(150,390,150,30);
      add(adhr);
      
      adhrField=new JTextField();
      adhrField.setBounds(350,390,300,30);
      adhrField.setFont(new Font("arial",Font.BOLD,18));
       add( adhrField);
       
     JLabel sin=new JLabel("Senior Citizen:");
     sin.setFont(new Font("raleway" ,Font.BOLD,18));
    sin.setBounds(150,430,150,30);
    add(sin);
      
      yes = new JRadioButton(" Yes");
      yes .setBounds(350,430,60,30);
      yes.setBackground(Color.white);
      add( yes );
       
      no = new JRadioButton(" No");
      no .setBounds(450,430,60,30);
      no.setBackground(Color.white);
      add( no);
      
      ButtonGroup Singrp=new ButtonGroup();
      Singrp.add(yes);
      Singrp.add(no);
       
    JLabel acc=new JLabel("Existing Account:");
    acc.setFont(new Font("raleway" ,Font.BOLD,18));
    acc.setBounds(150,470,200,30);
    add( acc);
      
       hap = new JRadioButton(" Yes");
       hap .setBounds(350,480,60,30);
       hap.setBackground(Color.white);
      add(hap);
       
      gay = new JRadioButton(" No");
      gay .setBounds(450,480,60,30);
      gay.setBackground(Color.white);
      add(gay);
      
      ButtonGroup accgrp=new ButtonGroup();
      accgrp.add(hap);
      accgrp.add(gay);
     
   
     
      next=new JButton("Next");
      next.setBounds(550,530,100,30);
      next.setBackground(Color.black);
      next.setForeground(Color.white);
     next.addActionListener(this);
      add(next);
      
     getContentPane().setBackground(Color.white);
      
    setSize(800,680);
    setVisible(true);
    setLocation(350,80);
    setTitle("Page No 2:Additional Details");
}
    
     public void actionPerformed(ActionEvent ae){
         
          String srel= (String)Rel.getSelectedItem();
          String scat= (String)Cat.getSelectedItem();
          String sinc= (String)Inco.getSelectedItem();
          String sedu= (String)Edu.getSelectedItem();
          String socc= (String)Occ.getSelectedItem();
     
           String  sin=null;
            if(yes.isSelected()){
                sin="Yes";
            }else if(no.isSelected()){
                sin="No";
            }
          String acc=null;
            if(hap.isSelected()){
                acc="Yes";
            }else if(gay.isSelected()){
                acc="No";
     }
            String  pan= panField.getText();
            String  adhr=  adhrField.getText();

        
        try{
            if(pan.equals("")){
                JOptionPane.showMessageDialog(null,"All Field are Required");
            }else{
                conn c =new conn();  
                        String query ="insert into signuptwo values('"+fromno+"','"+srel+"','"+scat+"','"+sinc+"','"+sedu+"','"+socc+"','"+sin+"','"+acc+"','"+pan+"','"+adhr+"')"; 
                c.s.executeUpdate(query);    
            }
            
            setVisible(false);
            new SignupThree(fromno).setVisible(true);
            
        }catch(Exception e){
            System.out.println(e);
        }
    }
    
    public static void main (String args[]){
    new SignupTwo (" ");
}
}




