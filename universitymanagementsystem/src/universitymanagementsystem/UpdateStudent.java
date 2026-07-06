package universitymanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import com.toedter.calendar.JDateChooser;

public class UpdateStudent extends JFrame implements ActionListener{

        JTextField tfcourse, tfadress, tfphone, tfemail, tfbranch;
        JLabel labelrollno;
        JButton submit, cancel;
        Choice lblrollno, crollno;

        UpdateStudent () {
            setSize(900, 620);
            setLocation(220, 50);

            setLayout(null);

            JLabel heading = new JLabel("Update Student Details");
            heading.setBounds(50, 10, 500, 50);
            heading.setFont(new Font("Tahoma", Font.ITALIC,20));
            add(heading);

            JLabel lblrollnumber = new JLabel("Select Roll Number");
            lblrollnumber.setBounds(50, 100, 200, 20);
            lblrollnumber.setFont(new Font("serif", Font.PLAIN,20));
            add(lblrollnumber);

            crollno = new Choice();
            crollno.setBounds(250, 100, 200, 20);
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
            lblname.setBounds(20, 150, 100, 30);
            lblname.setFont(new Font("serif", Font.BOLD,18));
            add(lblname);

            JLabel labelname = new JLabel();
            labelname.setBounds(120, 150, 150, 30);
            labelname.setFont(new Font("Tahoma", Font.PLAIN,18));
            add(labelname);

            JLabel lblfname = new JLabel("Father Name");
            lblfname.setBounds(400, 150, 200, 30);
            lblfname.setFont(new Font("serif", Font.BOLD,18));
            add(lblfname);

            JLabel labelfname = new JLabel();
            labelfname.setBounds(600, 150, 150, 30);
            labelfname.setFont(new Font("Tahoma", Font.PLAIN,18));
            add(labelfname);

            JLabel lblrollno = new JLabel("Roll No");
            lblrollno.setBounds(20, 200, 200, 30);
            lblrollno.setFont(new Font("serif", Font.BOLD,18));
            add(lblrollno);

            labelrollno = new JLabel();
            labelrollno.setBounds(120, 200, 200, 30);
            labelrollno.setFont(new Font("serif", Font.BOLD,18));
            add(labelrollno);

            JLabel lbldob = new JLabel("Date of Birth");
            lbldob.setBounds(400, 200, 200, 30);
            lbldob.setFont(new Font("serif", Font.BOLD,18));
            add(lbldob);

             JLabel labeldob = new JLabel();
            labeldob.setBounds(600, 200, 150, 30);
            add(labeldob);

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

            JLabel labelx = new JLabel();
            labelx.setBounds(600, 300, 150, 30);
            labelx.setFont(new Font("serif", Font.BOLD,18));
            add(labelx);

            JLabel lblxii = new JLabel("Class XII (%)");
            lblxii.setBounds(12, 350, 200, 30);
            lblxii.setFont(new Font("serif", Font.BOLD,18));
            add(lblxii);

            JLabel labelxii = new JLabel();
            labelxii.setBounds(120, 350, 150, 30);
            labelxii.setFont(new Font("serif", Font.BOLD,18));
            add(labelxii);

            JLabel lblcnic = new JLabel("CNIC Number");
            lblcnic.setBounds(400, 350, 200, 30);
            lblcnic.setFont(new Font("serif", Font.BOLD,18));
            add(lblcnic);

            JLabel labelcnic = new JLabel();
            labelcnic.setBounds(600, 350, 150, 30);
            labelcnic.setFont(new Font("serif", Font.BOLD,18));
            add(labelcnic);

            JLabel lblcourse = new JLabel("Course");
            lblcourse.setBounds(15, 400, 200, 30);
            lblcourse.setFont(new Font("serif", Font.BOLD,18));
            add(lblcourse);

            tfcourse = new JTextField();
            tfcourse.setBounds(120, 400, 150,30);
            add(tfcourse);

            JLabel lblbranch = new JLabel("Branch");
            lblbranch.setBounds(400, 400, 200, 30);
            lblbranch.setFont(new Font("serif", Font.BOLD,18));
            add(lblbranch);

            tfbranch = new JTextField();
            tfbranch.setBounds(600, 400, 150,30);
            add(tfbranch);

            crollno.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent ie) {

            try {
                Conn c = new Conn();
                String query = "select * from Student where rollno ='"+crollno.getSelectedItem()+"'";
                ResultSet rs = c.s.executeQuery(query);
                while(rs.next()) {
                    labelname.setText(rs.getString("name"));
                    labelfname.setText(rs.getString("fname"));
                    labeldob.setText(rs.getString("dob"));
                    tfadress.setText(rs.getString("address"));
                    tfphone.setText(rs.getString("phone"));
                    tfemail.setText(rs.getString("email"));
                    labelx.setText(rs.getString("class_x"));
                    labelxii.setText(rs.getString("class_xii"));
                    labelcnic.setText(rs.getString("cnic"));
                    labelrollno.setText(rs.getString("rollno"));
                    tfcourse.setText(rs.getString("course"));
                    tfbranch.setText(rs.getString("branch"));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
                }
            });


            submit = new JButton("Update");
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
                String rollno = labelrollno.getText();
                String address = tfadress.getText();
                String phone = tfphone.getText();
                String email = tfemail.getText();
                String course = (String) tfcourse.getText();
                String branch = (String) tfbranch.getText();

                try {
                    String query = "update Student set address = '"+address+"', phone = '"+phone+"', email = '"+email+"', " +
                            "course = '"+course+"', branch = '"+branch+"' where rollno = '"+rollno+"'";

                    Conn con = new Conn();
                    con.s.executeUpdate(query);

                    JOptionPane.showMessageDialog(null, "Student Details Updated Successfully");
                    setVisible(false);
                }catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                setVisible(false);
            }
        }


        static void main(String[] args) {
            new UpdateStudent();
        }
    }















