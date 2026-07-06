package universitymanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.ResultSet;

public class StudentFeeForm extends JFrame implements ActionListener {

    Choice crollno;
    JComboBox cbbranch, cbcourse, cbsemester;
    JLabel labeltotal;
    JButton update, pay, back;

    StudentFeeForm() {
        setSize(900, 500);
        setLocation(250, 100);
        setLayout(null);

        getContentPane().setBackground(Color.WHITE);


        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/fee.jpg"));
        Image i2 = i1.getImage().getScaledInstance(500, 300, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(400, 50, 500, 300);
        add(image);

        JLabel lblrollnumber = new JLabel("Select Roll Number");
        lblrollnumber.setBounds(40, 60, 150, 20);
        lblrollnumber.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(lblrollnumber);

        crollno = new Choice();
        crollno.setBounds(200, 60, 150, 16);
        add(crollno);

        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from Student");
            while (rs.next()) {
                crollno.add(rs.getString("rollno"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        JLabel lblname = new JLabel("Name");
        lblname.setBounds(40, 100, 150, 30);
        lblname.setFont(new Font("Tahoma", Font.BOLD, 18));
        add(lblname);

        JLabel labelname = new JLabel();
        labelname.setBounds(200, 100, 150, 30);
        labelname.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(labelname);

        JLabel lblfname = new JLabel("Father Name");
        lblfname.setBounds(40, 140, 150, 30);
        lblfname.setFont(new Font("Tahoma", Font.BOLD, 18));
        add(lblfname);

        JLabel labelfname = new JLabel();
        labelfname.setBounds(200, 140, 150, 30);
        labelfname.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(labelfname);

        try {
            Conn c = new Conn();
            String query = "select * from Student where rollno ='" + crollno.getSelectedItem() + "'";
            ResultSet rs = c.s.executeQuery(query);
            while (rs.next()) {
                labelname.setText(rs.getString("name"));
                labelfname.setText(rs.getString("fname"));

            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        crollno.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent ie) {

                try {
                    Conn c = new Conn();
                    String query = "select * from Student where rollno ='"+crollno.getSelectedItem()+"'";
                    ResultSet rs = c.s.executeQuery(query);
                    while(rs.next()) {
                        labelname.setText(rs.getString("name"));
                        labelfname.setText(rs.getString("fname"));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });

        JLabel lblcourse = new JLabel("Course");
        lblcourse.setBounds(40, 180, 150, 30);
        lblcourse.setFont(new Font("Tahoma", Font.BOLD,18));
        add(lblcourse);

        String course [] = {"B.S", "B.Tech", "BBA", "Bsc", "MBA", "M.com", "M.phil", "M.sc"};
        cbcourse = new JComboBox(course);
        cbcourse.setBounds(200, 180, 150,30);
        cbcourse.setBackground(Color.WHITE);
        add(cbcourse);

        JLabel lblbranch = new JLabel("Branch");
        lblbranch.setBounds(40, 220, 150, 30);
        lblbranch.setFont(new Font("Tahoma", Font.BOLD,18));
        add(lblbranch);

        String branch [] = {"Computer Science", "Electronics", "Mechanical", "Civil", "IT", "Software Engineering","E.Commerce", "MLT", "Pharmacy", "English", "Physics", "Phsycology", "Electrical Engineering", "AI", "Cyber Security"};
        cbbranch = new JComboBox(branch);
        cbbranch.setBounds(200, 220, 150,30);
        cbbranch.setBackground(Color.WHITE);
        add(cbbranch);

        JLabel lblsemester = new JLabel("Semester");
        lblsemester.setBounds(40, 260, 150, 30);
        lblsemester.setFont(new Font("Tahoma", Font.BOLD, 18));
        add(lblsemester);

        String semester [] = {"Semester1", "Semester2", "Semester3", "Semester4", "Semester5", "Semester6", "Semester7", "Semester8"};
        cbsemester = new JComboBox(semester);
        cbsemester.setBounds(200, 260, 150, 20);
        cbsemester.setBackground(Color.WHITE);
        add(cbsemester);

        JLabel lbltotal = new JLabel("Total Payable");
        lbltotal.setBounds(40, 300, 150, 20);
        lbltotal.setFont(new Font("Tahoma", Font.BOLD,18));
        add(lbltotal);

        labeltotal = new JLabel("");
        labeltotal.setBounds(200, 300, 150, 20);
        labeltotal.setFont(new Font("Tahoma", Font.PLAIN,18));
        add(labeltotal);

        update = new JButton("Update");
        update.setBounds(30, 380, 100, 30);
        update.setBackground(Color.BLACK);
        update.setForeground(Color.WHITE);
        update.addActionListener(this);
        update.setFont(new Font("serif", Font.BOLD, 16));
        add(update);

        pay = new JButton("Pay Fee");
        pay.setBounds(150, 380, 100, 30);
        pay.setBackground(Color.BLACK);
        pay.setForeground(Color.WHITE);
        pay.addActionListener(this);
        pay.setFont(new Font("serif", Font.BOLD, 16));
        add(pay);

        back = new JButton("Back");
        back.setBounds(270, 380, 100, 30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        back.setFont(new Font("serif", Font.BOLD, 16));
        add(back);




        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == update){
            String course = (String) cbcourse.getSelectedItem();
            String semester = (String) cbsemester.getSelectedItem();
            try {
                Conn c = new Conn();
                ResultSet rs = c.s.executeQuery("select * from fee where course ='"+course+"'");
                while (rs.next()) {
                    labeltotal.setText(rs.getString(semester));
                }
            } catch (Exception e){
                e.printStackTrace();
            }
        } else if (ae.getSource() == pay) {
            String rollno = crollno.getSelectedItem();
            String course = (String) cbcourse.getSelectedItem();
            String semester = (String) cbsemester.getSelectedItem();
            String branch = (String) cbbranch.getSelectedItem();
            String total = labeltotal.getText();
            try {
                Conn c = new Conn();
                String query = "insert into collegefee values ('"+rollno+"', '"+course+"', '"+branch+"', '"+semester+"', '"+total+"')";

                JOptionPane.showMessageDialog(null, "College Fee Submitted Successfully");
                setVisible(false);
                c.s.executeUpdate(query);
            } catch (Exception e){
                e.printStackTrace();
            }
        } else {
            setVisible(false);
        }
    }

    static void main(String[] args) {
        new StudentFeeForm();
    }

}
