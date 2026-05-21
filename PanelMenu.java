import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class PanelMenu extends JPanel {

    JTextField txtId, txtNama, txtHarga, txtCari;

    JTable table;
    DefaultTableModel model;

    public PanelMenu() {

        setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(5,2));

        txtId = new JTextField();
        txtNama = new JTextField();
        txtHarga = new JTextField();
        txtCari = new JTextField();

        form.add(new JLabel("ID"));
        form.add(txtId);

        form.add(new JLabel("Nama Menu"));
        form.add(txtNama);

        form.add(new JLabel("Harga"));
        form.add(txtHarga);

        form.add(new JLabel("Cari"));
        form.add(txtCari);

        JButton btnTambah = new JButton("Tambah");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnCari = new JButton("Cari");

        form.add(btnTambah);
        form.add(btnUbah);

        add(form, BorderLayout.NORTH);

        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Nama");
        model.addColumn("Harga");

        table = new JTable(model);

        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bawah = new JPanel();

        bawah.add(btnHapus);
        bawah.add(btnCari);

        add(bawah, BorderLayout.SOUTH);

        loadData();

        btnTambah.addActionListener(e -> tambahMenu());
        btnUbah.addActionListener(e -> ubahMenu());
        btnHapus.addActionListener(e -> hapusMenu());
        btnCari.addActionListener(e -> cariMenu());
    }

    private void loadData() {

        model.setRowCount(0);

        try (Connection conn = KoneksiDB.getConnection()) {

            Statement st = conn.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM menu");

            while (rs.next()) {

                model.addRow(new Object[]{
                        rs.getInt("id_menu"),
                        rs.getString("nama_menu"),
                        rs.getInt("harga")
                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Gagal load data");
        }
    }

    private void tambahMenu() {

        try (Connection conn = KoneksiDB.getConnection()) {

            String sql =
                    "INSERT INTO menu(nama_menu,harga) VALUES(?,?)";

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setString(1, txtNama.getText());
            pst.setInt(2,
                    Integer.parseInt(txtHarga.getText()));

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Menu berhasil ditambahkan");

            loadData();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Gagal tambah");
        }
    }

    private void ubahMenu() {

        try (Connection conn = KoneksiDB.getConnection()) {

            String sql =
                    "UPDATE menu SET nama_menu=?, harga=? WHERE id_menu=?";

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setString(1, txtNama.getText());
            pst.setInt(2,
                    Integer.parseInt(txtHarga.getText()));
            pst.setInt(3,
                    Integer.parseInt(txtId.getText()));

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Menu berhasil diubah");

            loadData();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Gagal ubah");
        }
    }

    private void hapusMenu() {

        try (Connection conn = KoneksiDB.getConnection()) {

            String sql =
                    "DELETE FROM menu WHERE id_menu=?";

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setInt(1,
                    Integer.parseInt(txtId.getText()));

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Menu berhasil dihapus");

            loadData();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Gagal hapus");
        }
    }

    private void cariMenu() {

        model.setRowCount(0);

        try (Connection conn = KoneksiDB.getConnection()) {

            String sql =
                    "SELECT * FROM menu WHERE nama_menu LIKE ?";

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setString(1,
                    "%" + txtCari.getText() + "%");

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{
                        rs.getInt("id_menu"),
                        rs.getString("nama_menu"),
                        rs.getInt("harga")
                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Gagal cari");
        }
    }
}