import javax.swing.*;
import java.awt.*;

public class PanelBeranda extends JPanel {

    public PanelBeranda() {

        setLayout(new BorderLayout());

        JLabel lblJudul = new JLabel(
                "SELAMAT DATANG KAKAK ADMIN",
                SwingConstants.CENTER);

        lblJudul.setFont(new Font("Arial", Font.BOLD, 24));

        add(lblJudul, BorderLayout.NORTH);

        JLabel lblGambar = new JLabel();

        try {

            ImageIcon icon = new ImageIcon("logoku.png");

            Image img = icon.getImage().getScaledInstance(
                    300, 300, Image.SCALE_SMOOTH);

            lblGambar.setIcon(new ImageIcon(img));

        } catch (Exception e) {

            lblGambar.setText("Gambar tidak ditemukan");
        }

        lblGambar.setHorizontalAlignment(SwingConstants.CENTER);

        add(lblGambar, BorderLayout.CENTER);
    }
}