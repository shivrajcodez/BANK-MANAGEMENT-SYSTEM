package bank.management.system;

import java.awt.*;
import javax.swing.*;
import java.util.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;

public class Signupone extends JFrame implements ActionListener {

    long random;
    JTextField nameTextField,fnameTextField,dobTextField,emailTextField,addressTextField,cityTextField,stateTextField,pinTextField;
    JButton next;
    JRadioButton male,female,others,marrid,unmarrid;
    JDateChooser dateChooser;

    Signupone(){

        setLayout(null);


        Random ran=new Random();
        random = Math.abs(ran.nextLong() %9000L)+1000L;

        JLabel formno = new JLabel("APPLICATION FORM NO. "+random);
        formno.setFont(new Font("Railway",Font.BOLD,38));
        formno.setBounds(140, 20, 600, 40);
        add(formno);

        JLabel personaldetails = new JLabel("Name :");
        personaldetails.setFont(new Font("Railway",Font.BOLD,20));
        personaldetails.setBounds(100, 140, 100, 30);
        add(personaldetails);

        nameTextField = new JTextField();
        nameTextField.setFont(new Font("Railway",Font.BOLD,14));
        nameTextField.setBounds(300,140,400,30);
        add(nameTextField);

        JLabel name = new JLabel("Name :");
        name.setFont(new Font("Railway",Font.BOLD,20));
        name.setBounds(100, 140, 100, 30);
        add(name);

        JLabel fname = new JLabel("Fathers Name :");
        fname.setFont(new Font("Railway",Font.BOLD,22));
        fname.setBounds(100, 190, 200, 30);
        add(fname);

        fnameTextField = new JTextField();
        fnameTextField.setFont(new Font("Railway",Font.BOLD,14));
        fnameTextField.setBounds(300,190,400,30);
        add(fnameTextField);


        JLabel dob = new JLabel("Date of Birth :");
        dob.setFont(new Font("Railway",Font.BOLD,22));
        dob.setBounds(100, 240, 200, 30);
        add(dob);

        dateChooser = new JDateChooser();
        dateChooser.setBounds(300, 240, 400, 30);
        dateChooser.setForeground(new Color(105,105,105));
        add(dateChooser);

        JLabel gender = new JLabel("Gender :");
        gender.setFont(new Font("Railway",Font.BOLD,22));
        gender.setBounds(100, 290, 200, 30);
        add(gender);

        male = new JRadioButton("MALE");
        male.setBounds(300, 290, 60, 30);
        male.setBackground(Color.WHITE);
        add (male);
        female = new JRadioButton("FEMALE");
        female.setBounds(450, 290, 120, 30);
        female.setBackground(Color.WHITE);
        add (female);

        ButtonGroup gendergroup=new ButtonGroup();
        gendergroup.add(male);
        gendergroup.add(female);

        JLabel mail = new JLabel("Email Address :");
        mail.setFont(new Font("Railway",Font.BOLD,22));
        mail.setBounds(100, 340, 200, 30);
        add(mail);

        emailTextField = new JTextField();
        emailTextField.setFont(new Font("Railway",Font.BOLD,14));
        emailTextField.setBounds(300,340,400,30);
        add(emailTextField);

        JLabel marital = new JLabel("Marital Status :");
        marital.setFont(new Font("Railway",Font.BOLD,22));
        marital.setBounds(100, 390, 200, 30);
        add(marital);

        marrid = new JRadioButton("Marrid");
        marrid.setBounds(300, 390, 100, 30);
        marrid.setBackground(Color.WHITE);
        add (marrid);
        unmarrid = new JRadioButton("Unmarrid");
        unmarrid.setBounds(450, 390, 100, 30);
        unmarrid.setBackground(Color.WHITE);
        add (unmarrid);
        others = new JRadioButton("Others");
        others.setBounds(630, 390, 100, 30);
        others.setBackground(Color.WHITE);
        add (others);

        ButtonGroup martialgroup=new ButtonGroup();
        martialgroup.add(marrid);
        martialgroup.add(unmarrid);
        martialgroup.add(others);


        JLabel address = new JLabel("Address :");
        address.setFont(new Font("Railway",Font.BOLD,22));
        address.setBounds(100, 440, 200, 30);
        add(address);

        addressTextField = new JTextField();
        addressTextField.setFont(new Font("Railway",Font.BOLD,14));
        addressTextField.setBounds(300,440,400,30);
        add(addressTextField);

        JLabel city = new JLabel("City :");
        city.setFont(new Font("Railway",Font.BOLD,22));
        city.setBounds(100, 490, 200, 30);
        add(city);

        cityTextField = new JTextField();
        cityTextField.setFont(new Font("Railway",Font.BOLD,14));
        cityTextField.setBounds(300,490,400,30);
        add(cityTextField);

        JLabel state = new JLabel("State :");
        state.setFont(new Font("Railway",Font.BOLD,22));
        state.setBounds(100, 540, 200, 30);
        add(state);

        stateTextField = new JTextField();
        stateTextField.setFont(new Font("Railway",Font.BOLD,14));
        stateTextField.setBounds(300,540,400,30);
        add(stateTextField);

        JLabel pincode = new JLabel("Pincode :");
        pincode.setFont(new Font("Railway",Font.BOLD,22));
        pincode.setBounds(100, 590, 200, 30);
        add(pincode);

        pinTextField = new JTextField();
        pinTextField.setFont(new Font("Railway",Font.BOLD,14));
        pinTextField.setBounds(300,590,400,30);
        add(pinTextField);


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
        String name = nameTextField.getText();
        String fname = fnameTextField.getText();
        String dob = ((JTextField)dateChooser.getDateEditor().getUiComponent()).getText();
        String gender = null;
        if(male.isSelected()){
            gender = "Male";
        }else if(female.isSelected()){
            gender = "Female";
        }

        String email = emailTextField.getText();
        String marital = null;
        if (marrid.isSelected()){
            marital = "Marrid";
        }else if(unmarrid.isSelected()){
            marital = "Unmarrid";
        }else if(others.isSelected()){
            marital = "Other";
        }
        String address = addressTextField.getText();
        String city = cityTextField.getText();
        String state = stateTextField.getText();
        String pin = pinTextField.getText();

        try{
            if(name.equals("")){
                JOptionPane.showMessageDialog(null, "Name is required");
            }else{
                Conn c = new Conn();
                String query = "insert into signup values ('"+formno+"', '"+name+"', '"+fname+"', '"+dob+"', '"+gender+"', '"+email+"', '"+marital+"', '"+address+"', '"+city+"', '"+pin+"', '"+state+"')";
                c.s.executeUpdate(query);

                setVisible(false);
                new Signuptwo(formno).setVisible(true);
            }
        }catch(Exception e){
            System.out.println(e);
        }
    }
    public static void main(String[] args) {
        new Signupone();

    }
}
