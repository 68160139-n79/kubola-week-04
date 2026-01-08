import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JOptionPane;
public class Lab04_8 {
    public static void main(String[] args) {
        JFrame win = new JFrame("BMI Calculator");
        win.setSize(400, 300);
        win.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        Font font = new Font("Serif", Font.PLAIN, 18);

        JLabel lbWeight = new JLabel("Weight (kg):");
        lbWeight.setBounds(30, 30, 120, 30);
        lbWeight.setFont(font);
        panel.add(lbWeight);

        JTextField txtWeight = new JTextField();
        txtWeight.setBounds(160, 30, 150, 30);
        panel.add(txtWeight);

        JLabel lbHeight = new JLabel("Height (cm):");
        lbHeight.setBounds(30, 70, 120, 30);
        lbHeight.setFont(font);
        panel.add(lbHeight);

        JTextField txtHeight = new JTextField();
        txtHeight.setBounds(160, 70, 150, 30);
        panel.add(txtHeight);

        JButton btnCalc = new JButton("Calculate BMI");
        btnCalc.setBounds(120, 120, 150, 35);
        panel.add(btnCalc);

        JLabel lbBMI = new JLabel("BMI:");
        lbBMI.setBounds(30, 170, 300, 30);
        lbBMI.setFont(font);
        panel.add(lbBMI);

        JLabel lbResult = new JLabel("Result:");
        lbResult.setBounds(30, 210, 300, 30);
        lbResult.setFont(font);
        panel.add(lbResult);

        btnCalc.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double weight = Double.parseDouble(txtWeight.getText());
                    double heightCm = Double.parseDouble(txtHeight.getText());
                    double heightM = heightCm / 100;
                    double bmi = weight / (heightM * heightM);
                    lbBMI.setText(String.format("BMI: %.2f", bmi));
                    String result;
                    if (bmi < 18.5) {
                        result = "Underweight";
                    } else if (bmi < 23) {
                        result = "Normal";
                    } else if (bmi < 25) {
                        result = "Overweight";
                    } else {
                        result = "Obese";
                    }
                    lbResult.setText("Result: " + result);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(win,
                            "Please enter valid numbers",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        win.add(panel);
        win.setVisible(true);
    }
}
