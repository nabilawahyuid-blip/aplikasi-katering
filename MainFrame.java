import javax.swing.*;

public class MainFrame extends JFrame {

    public MainFrame() {

        setTitle("Aplikasi Manajemen Katering");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTabbedPane tabbedPane = new JTabbedPane();

        tabbedPane.addTab("Beranda", new PanelBeranda());
        tabbedPane.addTab("Menu", new PanelMenu());
        tabbedPane.addTab("Pelanggan", new PanelPelanggan());
        tabbedPane.addTab("Pemesanan", new PanelPemesanan());
        tabbedPane.addTab("Laporan", new PanelLaporan());

        add(tabbedPane);
    }

    public static void main(String[] args) {
        new MainFrame().setVisible(true);
    }
}