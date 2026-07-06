package universitymanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import com.toedter.calendar.JDateChooser;

public class AddTeacher extends JFrame implements ActionListener{

    JTextField tfname, tffname, tfadress, tfphone, tfemail, tfx, tfxii, tfcnic;
    JLabel labelempid;
    JDateChooser dcdob;
    JComboBox cbcourse, cbbranch;
    JButton submit, cancel;

    Random ran = new Random();
    long first4 = Math.abs(ran.nextLong() % 9000L) + 1000L;

    AddTeacher () {
        setSize(900, 620);
        setLocation(220, 50);

        setLayout(null);

        JLabel heading = new JLabel("New Teacher Details");
        heading.setBounds(300, 30, 400, 30);
        heading.setFont(new Font("serif", Font.BOLD,20));
        add(heading);

        JLabel lblname = new JLabel("Name");
        lblname.setBounds(20, 150, 100, 30);
        lblname.setFont(new Font("serif", Font.BOLD,18));
        add(lblname);

        tfname = new JTextField();
        tfname.setBounds(120, 150, 150, 30);
        add(tfname);

        JLabel  lblfname= new JLabel("Father Name");
        lblfname.setBounds(400, 150, 200, 30);
        lblfname.setFont(new Font("serif", Font.BOLD,18));
        add(lblfname);

        tffname = new JTextField();
        tffname.setBounds(600, 150, 150, 30);
        add(tffname);

        JLabel lblempid = new JLabel("Employee Id");
        lblempid.setBounds(20, 200, 200, 30);
        lblempid.setFont(new Font("serif", Font.BOLD,18));
        add(lblempid);

        labelempid = new JLabel("101"+first4);
        labelempid.setBounds(120, 200, 200, 30);
        labelempid.setFont(new Font("serif", Font.BOLD,18));
        add(labelempid);

        JLabel lbldob = new JLabel("Date of Birth");
        lbldob.setBounds(400, 200, 200, 30);
        lbldob.setFont(new Font("serif", Font.BOLD,18));
        add(lbldob);

        dcdob = new JDateChooser();
        dcdob.setBounds(600, 200, 150, 30);
        add(dcdob);

        JLabel lbladdress = new JLabel("Address");
        lbladdress.setBounds(20, 250, 200, 30);
        lbladdress.setFont(new Font("serif", Font.BOLD,18));
        add(lbladdress);

        tfadress = new JTextField();
        tfadress.setBounds(120, 250, 150, 30);
        add(tfadress);

        JLabel lblphone = new JLabel("Phone Number");
        lblphone.setBounds(400, 250, 200, 30);
        lblphone.setFont(new Font("serif", Font.BOLD,18));
        add(lblphone);

        tfphone = new JTextField();
        tfphone.setBounds(600, 250, 150, 30);
        add(tfphone);

        JLabel lblemail = new JLabel("Email Id");
        lblemail.setBounds(20, 300, 200, 30);
        lblemail.setFont(new Font("serif", Font.BOLD,18));
        add(lblemail);

        tfemail = new JTextField();
        tfemail.setBounds(120, 300, 150, 30);
        add(tfemail);

        JLabel lblx = new JLabel("Class X (%)");
        lblx.setBounds(400, 300, 200, 30);
        lblx.setFont(new Font("serif", Font.BOLD,18));
        add(lblx);

        tfx = new JTextField();
        tfx.setBounds(600, 300, 150, 30);
        add(tfx);

        JLabel lblxii = new JLabel("Class XII (%)");
        lblxii.setBounds(12, 350, 200, 30);
        lblxii.setFont(new Font("serif", Font.BOLD,18));
        add(lblxii);

        tfxii = new JTextField();
        tfxii.setBounds(120, 350, 150, 30);
        add(tfxii);

        JLabel lblcnic = new JLabel("CNIC Number");
        lblcnic.setBounds(400, 350, 200, 30);
        lblcnic.setFont(new Font("serif", Font.BOLD,18));
        add(lblcnic);

        tfcnic = new JTextField();
        tfcnic.setBounds(600, 350, 150, 30);
        add(tfcnic);

        JLabel lblcourse = new JLabel("Qualification");
        lblcourse.setBounds(15, 400, 200, 30);
        lblcourse.setFont(new Font("serif", Font.BOLD,18));
        add(lblcourse);

        String course [] = {"B.S", "B.Tech", "BBA", "Bsc", "MBA", "M.com", "M.phil", "M.sc"};
        cbcourse = new JComboBox(course);
        cbcourse.setBounds(120, 400, 150,30);
        cbcourse.setBackground(Color.WHITE);
        add(cbcourse);

        JLabel lblbranch = new JLabel("Department");
        lblbranch.setBounds(400, 400, 200, 30);
        lblbranch.setFont(new Font("serif", Font.BOLD,18));
        add(lblbranch);

        String branch [] = {"Computer Science", "Electronics", "Mechanical", "Civil", "IT", "Software Engineering","E.Commerce", "MLT", "Pharmacy", "English", "Physics", "Phsycology", "Electrical Engineering", "AI", "Cyber Security"};
        cbbranch = new JComboBox(branch);
        cbbranch.setBounds(600, 400, 150,30);
        cbbranch.setBackground(Color.WHITE);
        add(cbbranch);

        submit = new JButton("Submit");
        submit.setBounds(250, 550, 120, 30);
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        submit.setFont(new Font("serif", Font.BOLD, 16));
        add(submit);

        cancel = new JButton("Cancel");
        cancel.setBounds(450, 550, 120, 30);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        cancel.setFont(new Font("serif", Font.BOLD, 16));
        add(cancel);





        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == submit) {
            String name = tfname.getText();
            String fname = tffname.getText();
            String rollno = labelempid.getText();
            String dob = ((JTextField) dcdob.getDateEditor().getUiComponent()).getText();
            String address = tfadress.getText();
            String phone = tfphone.getText();
            String email = tfemail.getText();
            String x = tfx.getText();
            String xii = tfxii.getText();
            String cnic = tfcnic.getText();
            String course = (String) cbcourse.getSelectedItem();
            String branch = (String) cbbranch.getSelectedItem();

            try {
                String query = "insert into Teacher values('"+name+"', '"+fname+"', '"+rollno+"', '"+dob+"', '"+address+"', '"+phone+"', '"+email+"', '"+x+"', '"+xii+"', '"+cnic+"', '"+course+"', '"+branch+"')";

                Conn con = new Conn();
                con.s.executeUpdate(query);

                JOptionPane.showMessageDialog(null, "Teacher Details Inserted Successfully");
                setVisible(false);
            }catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            setVisible(false);
        }
    }


    static void main(String[] args) {
        new AddTeacher();
    }
}

