package universitymanagementsystem;

import javax.swing.*;
import java.awt.*;

public class About extends JFrame {

    About () {
        setSize(700, 500);
        setLocation(300, 150);
        setLayout(null);

        getContentPane().setBackground(Color.WHITE);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/about.jpg"));
        Image i2 = i1.getImage().getScaledInstance(300, 200, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(350, 0, 300, 200);
        add(image);

        JLabel heading = new JLabel("<html>University<br/>Management System</html>");
        heading.setBounds(70, 20, 250, 130);
        heading.setFont(new Font("Tahoma", Font.BOLD,24));
        add(heading);

        JLabel name = new JLabel("Developed By: Naveed Ali ");
        name.setBounds(70, 220, 500, 30);
        name.setFont(new Font("Tahoma", Font.BOLD,25));
        add(name);

        JLabel rollno = new JLabel("Roll Number: F24 - 682");
        rollno.setBounds(70, 280, 500, 30);
        rollno.setFont(new Font("Tahoma", Font.BOLD,25));
        add(rollno);

        JLabel email = new JLabel("Email: naveed3131472@gmail.com");
        email.setBounds(70, 340, 500, 30);
        email.setFont(new Font("Tahoma", Font.BOLD,25));
        add(email);

        JLabel contact = new JLabel("Contact: 0328-9950714");
        contact.setBounds(70, 410, 500, 30);
        contact.setFont(new Font("Tahoma", Font.BOLD,25));
        add(contact);





        setVisible(true);
    }




    static void main(String[] args) {
        new About();
    }
}
