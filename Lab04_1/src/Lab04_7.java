import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
class Lab04_7 {

    static int n1, n2;
    static int count = 1;     
    static int score = 0;      
    static int correctAns;    
    static String math;        

    public static void main(String[] args) {

        JFrame win = new JFrame(" Ketsuda Thipprasoet 68160139 n79");
        win.setBounds(100, 100, 500, 300);
        win.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel subwin = new JPanel();
        subwin.setBackground(Color.pink); 

        JLabel label1 = new JLabel("" + n1);
        label1.setSize(30, 40);
        label1.setFont(new Font("Serif", Font.PLAIN, 40));
        subwin.add(label1);

        JLabel label3 = new JLabel(" " + math + " ");
        label3.setSize(30, 40);
        label3.setFont(new Font("Serif", Font.PLAIN, 40));
        subwin.add(label3);

        JLabel label2 = new JLabel("" + n2);
        label2.setSize(30, 40);
        label2.setFont(new Font("Serif", Font.PLAIN, 40));
        subwin.add(label2);

        JLabel label4 = new JLabel(" = ");
        label4.setSize(30, 40);
        label4.setFont(new Font("Serif", Font.PLAIN, 40));
        subwin.add(label4);

        JTextField ansBox = new JTextField(5);
        ansBox.setFont(new Font("Serif", Font.PLAIN, 40));

        JButton b1 = new JButton("Check");
        b1.setFont(new Font("Serif", Font.PLAIN, 20));

        generateQuestion(label1, label2, label3, ansBox);

        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int userAns = Integer.parseInt(ansBox.getText());

                if (userAns == correctAns) {
                    score++;
                }

                if (count == 10) {
                    JOptionPane.showMessageDialog(
                            null,
                            "Your score: " + score + " / 10"
                    );
                    b1.setEnabled(false);
                } else {
                    count++;
                    generateQuestion(label1, label2, label3, ansBox);
                }
            }
        });

        subwin.add(label1);
        subwin.add(label3);
        subwin.add(label2);
        subwin.add(label4);
        subwin.add(ansBox);
        subwin.add(b1);

        win.add(subwin);
        win.setVisible(true);
    }
    static void generateQuestion(JLabel l1, JLabel l2, JLabel l3, JTextField box) {
        n1 = (int)(Math.random() * 10);
        n2 = (int)(Math.random() * 10);
        int op = (int)(Math.random() * 3);

        if (op == 0) {
            math = "+";
            correctAns = n1 + n2;
        } else if (op == 1) {
            math = "-";
            correctAns = n1 - n2;
        } else {
            math = "*";
            correctAns = n1 * n2;
        }

        l1.setText("" + n1);
        l2.setText("" + n2);
        l3.setText(" " + math + " ");
        box.setText("");
    }
}