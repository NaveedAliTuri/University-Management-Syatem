package universitymanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class FeeStructure extends JFrame {

    FeeStructure () {

        setSize(1000,600);
        setLocation(190, 50);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);


        JLabel heading = new JLabel("Student Fee structure");
        heading.setBounds(50, 10, 400, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD,24));
        add(heading);

        JTable table =new JTable();

        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from fee");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            e.printStackTrace();
        }


        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(0, 60, 1000, 600);
        add(jsp);

        setVisible(true);
    }






    static void main(String[] args) {
        new FeeStructure();
    }
}
