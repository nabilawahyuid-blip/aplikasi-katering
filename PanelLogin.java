import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class PanelLogin extends JFrame {

    JTextField txtUser;
    JPasswordField txtPass;
    JButton btnLogin;

    public PanelLogin() {

        setTitle("Login Admin");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblTitle = new JLabel("LOGIN ADMIN");
        lblTitle.setBounds(120, 20, 200, 30);
        add(lblTitle);

        JLabel lblUser = new JLabel("Username");
        lblUser.setBounds(50, 70, 100, 25);
        add(lblUser);

        txtUser = new JTextField();
        txtUser.setBounds(150, 70, 180, 25);
        add(txtUser);

        JLabel lblPass = new JLabel("Password");
        lblPass.setBounds(50, 110, 100, 25);
        add(lblPass);

        txtPass = new JPasswordField();
        txtPass.setBounds(150, 110, 180, 25);
        add(txtPass);

        btnLogin = new JButton("Login");
        btnLogin.setBounds(150, 160, 100, 30);
        add(btnLogin);

        btnLogin.addActionListener(e -> login());
    }

    private void login() {

        String user = txtUser.getText();
        String pass = txtPass.getText();

        try (Connection conn = KoneksiDB.getConnection()) {

            String sql = "SELECT * FROM admin WHERE username=? AND password=?";

            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, user);
            pst.setString(2, pass);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                JOptionPane.showMessageDialog(this, "Login berhasil");

                new MainFrame().setVisible(true);

                dispose();

            } else {

                JOptionPane.showMessageDialog(this,
                        "Username/password salah");
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Koneksi database gagal");
        }
    }

    public static void main(String[] args) {

        new PanelLogin().setVisible(true);
    }
}