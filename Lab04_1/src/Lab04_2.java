import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class Lab04_2 {
    public static void main(String [] args){
        JFrame f = new JFrame();
        f.setTitle("Hello Ketsuda Thipprasoet 68160139 n79");
        f.setSize(500,300);
        f.setLayout(new FlowLayout());

        JLabel name = new JLabel();
        name.setText("Enter name: ");
        f.add(name);
        JTextField namebox = new JTextField(5);
        f.add(namebox);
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
        f.add(b1);
        f.add(label2);
        f.setVisible(true);

    }
}