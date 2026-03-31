import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Dashboard extends JFrame {
    private JPanel mainPanel;
    private JButton salesButton;
    private JButton logOutButton;

    Dashboard() {
        setContentPane(mainPanel);
        setTitle("Dashboard");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        salesButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Sales().setVisible(true);
                dispose();
            }
        });

        logOutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Log Out Successfully!");
                new Login().setVisible(true);
                dispose();
            }
        });
    }

    static void main(String[] args) {
        new Dashboard().setVisible(true);
    }
}
