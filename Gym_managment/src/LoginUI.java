import javax.swing.*;

public class LoginUI {

    public static void main(String[] args) {

        JFrame f = new JFrame("Login");

        JLabel userL = new JLabel("Username:");
        JLabel passL = new JLabel("Password:");

        JTextField user = new JTextField();
        JPasswordField pass = new JPasswordField();

        JButton login = new JButton("Login");

        userL.setBounds(50,50,100,30);
        user.setBounds(150,50,150,30);

        passL.setBounds(50,100,100,30);
        pass.setBounds(150,100,150,30);

        login.setBounds(120,160,100,40);

        f.add(userL); f.add(user);
        f.add(passL); f.add(pass);
        f.add(login);

        f.setSize(350,250);
        f.setLayout(null);
        f.setLocationRelativeTo(null);
        f.setVisible(true);

        login.addActionListener(e -> {
            if(user.getText().equals("danny") &&
                    new String(pass.getPassword()).equals("danny")) {

                f.dispose();
                new GYM_UI();

            } else {
                JOptionPane.showMessageDialog(f, "Invalid Login 😒");
            }
        });
    }
}