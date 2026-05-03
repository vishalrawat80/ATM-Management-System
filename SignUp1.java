import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class SignUp1 extends JFrame implements ActionListener {

    JTextField namefield, fnamefield, emailfield, addressfield, cityfield, statefield, pincodefield, dobfield;
    JButton next;
    JRadioButton malebtn, femalebtn, othersbtn, married, notMarried, otherMarried;
    String formNo = "2912";

    SignUp1() {
        setLayout(null);

        JLabel heading = new JLabel("Application Form No. 2912");
        heading.setBounds(120, 20, 500, 40);
        heading.setFont(new Font("Times New Roman", Font.BOLD, 26));
        add(heading);

        JLabel pageno = new JLabel("Page 1: Personal Details");
        pageno.setBounds(180, 50, 300, 40);
        add(pageno);

        // Name
        addLabel("Name:", 100);
        namefield = addField(100);

        // Father Name
        addLabel("Father's Name:", 140);
        fnamefield = addField(140);

        // DOB (simple text field)
        addLabel("Date of Birth:", 180);
        dobfield = addField(180);

        // Gender
        addLabel("Gender:", 220);
        malebtn = addRadio("Male", 200, 220);
        femalebtn = addRadio("Female", 300, 220);
        othersbtn = addRadio("Others", 400, 220);

        ButtonGroup g1 = new ButtonGroup();
        g1.add(malebtn); g1.add(femalebtn); g1.add(othersbtn);

        // Email
        addLabel("Email:", 260);
        emailfield = addField(260);

        // Marital Status
        addLabel("Marital Status:", 300);
        married = addRadio("Married", 200, 300);
        notMarried = addRadio("Unmarried", 300, 300);
        otherMarried = addRadio("Others", 400, 300);

        ButtonGroup g2 = new ButtonGroup();
        g2.add(married); g2.add(notMarried); g2.add(otherMarried);

        // Address
        addLabel("Address:", 340);
        addressfield = addField(340);

        // City
        addLabel("City:", 380);
        cityfield = addField(380);

        // State
        addLabel("State:", 420);
        statefield = addField(420);

        // Pincode
        addLabel("Pincode:", 460);
        pincodefield = addField(460);

        // Button
        next = new JButton("Next");
        next.setBounds(400, 500, 100, 30);
        next.addActionListener(this);
        add(next);

        setSize(600, 600);
        setVisible(true);
        setLocation(400,100);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    // Helper methods
    JLabel addLabel(String text, int y) {
        JLabel l = new JLabel(text);
        l.setBounds(60, y, 200, 30);
        add(l);
        return l;
    }

    JTextField addField(int y) {
        JTextField t = new JTextField();
        t.setBounds(200, y, 300, 25);
        add(t);
        return t;
    }

    JRadioButton addRadio(String text, int x, int y) {
        JRadioButton r = new JRadioButton(text);
        r.setBounds(x, y, 100, 20);
        add(r);
        return r;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String gender = malebtn.isSelected() ? "Male" :
                        femalebtn.isSelected() ? "Female" : "Others";

        String marital = married.isSelected() ? "Married" :
                         notMarried.isSelected() ? "Unmarried" : "Others";

        JOptionPane.showMessageDialog(this,
                "Form Submitted\nName: " + namefield.getText() +
                "\nGender: " + gender);

    }

    public static void main(String[] args) {
        new SignUp1();
    }
}