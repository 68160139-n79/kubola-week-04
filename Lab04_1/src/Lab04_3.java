import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class Lab04_3{
    public static void main(String [] args){
        JFrame f = new JFrame();
        f.setTitle("Hello Ketsuda Thipprasoet 68160139 n79");
        f.setSize(500,300);
        //f.setLayout(new FlowLayout());

        JPanel p1 = new JPanel();
        p1.setLayout(new FlowLayout());
        p1.setBackground(new Color(247,175,247));

        JPanel p2 = new JPanel();
        p2.setLayout(new FlowLayout());
        p2.setBackground(new Color(155,214,203));

        JLabel name = new JLabel();
        name.setText("Enter name: ");
        p1.add(name);
        JTextField namebox = new JTextField(5);
        p1.add(namebox);
        JLabel label2 = new JLabel();
        JButton b1 = new JButton();
        b1.setText("Send");
        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = namebox.getText();
                label2.setText("Hello "+name);
                JOptionPane.showMessageDialog(null,"Hello "+name);
            }
        });
        p1.add(b1);
        p2.add(label2);
        f.add(p1,BorderLayout.CENTER);
        f.add(p2,BorderLayout.SOUTH);
        f.setVisible(true);
    }
}