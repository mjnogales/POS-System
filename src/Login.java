import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Login extends JFrame {
    private JTextField user;
    private JPasswordField pass;
    private JPanel mainPanel;
    private JButton loginButton;

    Login(){
        setContentPane(mainPanel);
        setTitle("Login");
        setSize(350,250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = user.getText();
                String password = new String(pass.getPassword());

                if (username.equals("admin") && password.equals("1234")){
                    JOptionPane.showMessageDialog(null,"Login Successful");
                    new Dashboard().setVisible(true);
                    dispose();
                }else{
                    JOptionPane.showMessageDialog(null,"Invalid Username or Password");
                }
            }
        });
    }
    static void main(String[] args) {
        new Login().setVisible(true);
    }
}