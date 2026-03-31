import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Sales extends  JFrame{
    private JPanel mainPanel;
    private JTextField PNt;
    private JTextField Pt;
    private JTextField Qt;
    private JButton calculateTotalButton;
    private JButton backButton;
    private JLabel total;

    Sales() {
        setContentPane(mainPanel);
        setTitle("Sales");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        calculateTotalButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                solve();
            }
        });


        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Dashboard().setVisible(true);
                dispose();
            }
        });

    }

    void solve() {
        try {
            double price = Double.parseDouble(Pt.getText());
            int quantity = Integer.parseInt(Qt.getText());
            double total1 = price * quantity;
            total.setText("P " + String.format("%.2f", total1));
        } catch (NumberFormatException ex) {
            total.setText("Invalid");
        }
    }
    static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Sales().setVisible(true));
    }
}

