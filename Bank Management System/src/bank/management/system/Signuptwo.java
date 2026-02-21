package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import com.toedter.calendar.JDateChooser;

public class Signuptwo extends JFrame implements ActionListener{

    long random;
    JTextField pan,aadhar;
    JButton next;
    JRadioButton syes,sno,eyes,eno;
    JComboBox religion,category,occupation,education,income;
    String formno;

    Signuptwo(String formno){
        this.formno = formno;
        setLayout(null);

        setTitle("NEW ACCOUNT APPLICATION FORM -PAGE2");

        JLabel additionaldetails = new JLabel("Page 2 : Additional Details");
        additionaldetails.setFont(new Font("Railway",Font.BOLD,20));
        additionaldetails.setBounds(290, 80, 400, 30);
        add(additionaldetails);


        JLabel name = new JLabel("Religion :");
        name.setFont(new Font("Railway",Font.BOLD,20));
        name.setBounds(100, 140, 100, 30);
        add(name);

        String valReligion[] = {"Hindu","Muslim","Sikh","Christian","Other"};
        religion = new JComboBox(valReligion);
        religion.setBounds(300, 140, 400, 30);
        religion.setBackground(Color.WHITE);
        add(religion);

        JLabel fname = new JLabel("Category :");
        fname.setFont(new Font("Railway",Font.BOLD,22));
        fname.setBounds(100, 190, 200, 30);
        add(fname);

        String valCategory[] = {"General","Obc","Sc","St","Other"};
        category = new JComboBox(valCategory);
        category.setBounds(300,190,400,30);
        category.setBackground(Color.WHITE);
        add(category);


        JLabel dob = new JLabel("Income :");
        dob.setFont(new Font("Railway",Font.BOLD,22));
        dob.setBounds(100, 240, 200, 30);
        add(dob);

        String incomeCategory[] = {"Null","<1,50,000","<2,50,000","<5,00,000","Upto 10,00,000"};
        income = new JComboBox(incomeCategory);
        income.setBounds(300,240,400,30);
        income.setBackground(Color.WHITE);
        add(income);

        JLabel gender = new JLabel("Educational :");
        gender.setFont(new Font("Railway",Font.BOLD,22));
        gender.setBounds(100, 290, 200, 30);
        add(gender);

        JLabel mail = new JLabel("Qualification :");
        mail.setFont(new Font("Railway",Font.BOLD,22));
        mail.setBounds(100, 315, 200, 30);
        add(mail);

        String educationalValues[] = {"Non Graduation","Graduation","Post Graduation","Doctrate","Other"};
        education = new JComboBox(educationalValues);
        education.setBounds(300,315,400,30);
        education.setBackground(Color.WHITE);
        add(education);

        JLabel marital = new JLabel("Occupation :");
        marital.setFont(new Font("Railway",Font.BOLD,22));
        marital.setBounds(100, 390, 200, 30);
        add(marital);


        String occupationValues[] = {"Salaried","Self employee","Bussiness","Retired","Student","Others"};
        occupation = new JComboBox(occupationValues);
        occupation.setBounds(300,390,400,30);
        occupation.setBackground(Color.WHITE);
        add(occupation);



        JLabel address = new JLabel("Pan number :");
        address.setFont(new Font("Railway",Font.BOLD,22));
        address.setBounds(100, 440, 200, 30);
        add(address);

        pan = new JTextField();
        pan.setFont(new Font("Railway",Font.BOLD,14));
        pan.setBounds(300,440,400,30);
        add(pan);

        JLabel city = new JLabel("Aadhar number :");
        city.setFont(new Font("Railway",Font.BOLD,22));
        city.setBounds(100, 490, 200, 30);
        add(city);

        aadhar = new JTextField();
        aadhar.setFont(new Font("Railway",Font.BOLD,14));
        aadhar.setBounds(300,490,400,30);
        add(aadhar);

        JLabel state = new JLabel("Senior citizen :");
        state.setFont(new Font("Railway",Font.BOLD,22));
        state.setBounds(100, 540, 200, 30);
        add(state);

        syes = new JRadioButton("Yes");
        syes.setBounds(300,540,200,30);
        syes.setBackground(Color.WHITE);
        add(syes);

        sno = new JRadioButton("No");
        sno.setBounds(450,540,200,30);
        sno.setBackground(Color.WHITE);
        add(sno);

        ButtonGroup maritalgroup = new ButtonGroup();
        maritalgroup.add(syes);
        maritalgroup.add(sno);

        JLabel pincode = new JLabel("Existing account :");
        pincode.setFont(new Font("Railway",Font.BOLD,22));
        pincode.setBounds(100, 590, 200, 30);
        add(pincode);


        eyes = new JRadioButton("Yes");
        eyes.setBounds(300,590,100,30);
        eyes.setBackground(Color.WHITE);
        add(eyes);

        eno = new JRadioButton("No");
        eno.setBounds(450,590,100,30);
        eno.setBackground(Color.WHITE);
        add(eno);

        ButtonGroup emaritalgroup = new ButtonGroup();
        emaritalgroup.add(eyes);
        emaritalgroup.add(eno);


        next = new JButton("NEXT");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Railway",Font.BOLD,14));
        next.setBounds(620, 660, 80, 30);
        next.addActionListener(this);
        add(next);


        getContentPane().setBackground(Color.WHITE);

        setSize(650,800);
        setLocation(350,10);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        String formno = ""+random;//long
        String sreligion = (String) religion.getSelectedItem();
        String scategory = (String) category.getSelectedItem();
        String sincome = (String) income.getSelectedItem();
        String seducation = (String) education.getSelectedItem();
        String soccupation = (String) occupation.getSelectedItem();
        String seniorcitizen = null;
        if(syes.isSelected()){
            seniorcitizen = "Yes";
        }else if(sno.isSelected()){
            seniorcitizen = "No";
        }

        String existingaccount = null;
        if (eyes.isSelected()){
            existingaccount = "Yes";
        }else if(eno.isSelected()){
            existingaccount = "No";
        }

        String span = pan.getText();
        String saadhar = aadhar.getText();

        try{

                Conn c = new Conn();
                String query = "insert into signuptwo values ('"+formno+"', '"+sreligion+"', '"+scategory+"', '"+sincome+"', '"+seducation+"', '"+soccupation+"', '"+span+"', '"+saadhar+"', '"+seniorcitizen+"', '"+existingaccount+"')";
                c.s.executeUpdate(query);

                    setVisible(false);
                    new Signupthree(formno).setVisible(true);

        }catch(Exception e){
            System.out.println(e);
        }
    }
    public static void main(String[] args) {
        new Signuptwo("");

    }
}
