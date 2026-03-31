import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Intro extends JFrame{
    private JPanel mainPanel;
    private JButton proceedButton;

    Intro() {
        setContentPane(mainPanel);
        setTitle("Intro");
        setSize(450, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        proceedButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Login().setVisible(true);
            }
        });
    }

    static void main(String[] args) {
        new Intro().setVisible(true);
    }
}

