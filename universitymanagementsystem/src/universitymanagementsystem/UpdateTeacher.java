package universitymanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;

public class UpdateTeacher extends JFrame implements ActionListener {

    JTextField tfcourse, tfadress, tfphone, tfemail, tfbranch;
    JLabel labelempid, labelname, labelfname, labeldob, labelx, labelxii, labelcnic;
    JButton submit, cancel;
    Choice cempid;

    UpdateTeacher () {

        setSize(900, 620);
        setLocation(220, 50);
        setLayout(null);

        JLabel heading = new JLabel("Update Teacher Details");
        heading.setBounds(50, 10, 500, 50);
        heading.setFont(new Font("Tahoma", Font.ITALIC,20));
        add(heading);

        JLabel lblrollnumber = new JLabel("Select Employee Id");
        lblrollnumber.setBounds(50, 100, 200, 20);
        lblrollnumber.setFont(new Font("serif", Font.PLAIN,20));
        add(lblrollnumber);

        cempid = new Choice();
        cempid.setBounds(250, 100, 200, 20);
        add(cempid);

        // ================= LOAD EMP IDs =================
        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select empid from Teacher");
            while (rs.next()) {
                cempid.add(rs.getString("empid"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // ================= LABELS =================
        addLabel("Name", 20, 150);
        labelname = addValueLabel(120, 150);

        addLabel("Father Name", 400, 150);
        labelfname = addValueLabel(600, 150);

        addLabel("Employee Id", 20, 200);
        labelempid = addValueLabel(120, 200);

        addLabel("Date of Birth", 400, 200);
        labeldob = addValueLabel(600, 200);

        addLabel("Address", 20, 250);
        tfadress = addTextField(120, 250);

        addLabel("Phone Number", 400, 250);
        tfphone = addTextField(600, 250);

        addLabel("Email Id", 20, 300);
        tfemail = addTextField(120, 300);

        addLabel("Class X (%)", 400, 300);
        labelx = addValueLabel(600, 300);

        addLabel("Class XII (%)", 20, 350);
        labelxii = addValueLabel(120, 350);

        addLabel("CNIC Number", 400, 350);
        labelcnic = addValueLabel(600, 350);

        addLabel("Education", 20, 400);
        tfcourse = addTextField(120, 400);

        addLabel("Department", 400, 400);
        tfbranch = addTextField(600, 400);

        // ================= ✅ FIX #1: LOAD FIRST RECORD =================
        if (cempid.getItemCount() > 0) {
            loadTeacherData(cempid.getItem(0)); // ✅ FIX
        }

        // ================= ITEM LISTENER =================
        cempid.addItemListener(e -> loadTeacherData(cempid.getSelectedItem())); // ✅ FIX

        submit = new JButton("Update");
        submit.setBounds(250, 550, 120, 30);
        submit.addActionListener(this);
        add(submit);

        cancel = new JButton("Cancel");
        cancel.setBounds(450, 550, 120, 30);
        cancel.addActionListener(this);
        add(cancel);

        setVisible(true);
    }

    // ================= ✅ FIX #2: CENTRAL DATA LOADER =================
    void loadTeacherData(String empid) {
        try {
            Conn c = new Conn();
            String query = "select * from Teacher where empid = '" + empid + "'";
            ResultSet rs = c.s.executeQuery(query);

            if (rs.next()) {
                labelname.setText(rs.getString("name"));
                labelfname.setText(rs.getString("fname"));
                labeldob.setText(rs.getString("dob"));
                tfadress.setText(rs.getString("address"));
                tfphone.setText(rs.getString("phone"));
                tfemail.setText(rs.getString("email"));
                labelx.setText(rs.getString("class_x"));
                labelxii.setText(rs.getString("class_xii"));
                labelcnic.setText(rs.getString("cnic"));
                labelempid.setText(rs.getString("empid"));
                tfcourse.setText(rs.getString("education"));
                tfbranch.setText(rs.getString("department"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == submit) {

            String query =
                    "update Teacher set address='" + tfadress.getText() +
                            "', phone='" + tfphone.getText() +
                            "', email='" + tfemail.getText() +
                            "', education='" + tfcourse.getText() +
                            "', department='" + tfbranch.getText() +
                            "' where empid='" + labelempid.getText() + "'";

            try {
                Conn c = new Conn();
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Teacher Details Updated Successfully");
                setVisible(false);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            setVisible(false);
        }
    }

    // ================= HELPER METHODS =================
    JLabel addValueLabel(int x, int y) {
        JLabel l = new JLabel();
        l.setBounds(x, y, 200, 30);
        add(l);
        return l;
    }

    JTextField addTextField(int x, int y) {
        JTextField t = new JTextField();
        t.setBounds(x, y, 150, 30);
        add(t);
        return t;
    }

    void addLabel(String text, int x, int y) {
        JLabel l = new JLabel(text);
        l.setBounds(x, y, 200, 30);
        add(l);
    }

    public static void main(String[] args) {
        new UpdateTeacher();
    }
}
