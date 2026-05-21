import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class PanelPelanggan extends JPanel {

    JTextField txtId, txtNama, txtAlamat, txtCari;

    JTable table;
    DefaultTableModel model;

    public PanelPelanggan() {

        setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(5,2));

        txtId = new JTextField();
        txtNama = new JTextField();
        txtAlamat = new JTextField();
        txtCari = new JTextField();

        form.add(new JLabel("ID Pelanggan"));
        form.add(txtId);

        form.add(new JLabel("Nama Pelanggan"));
        form.add(txtNama);

        form.add(new JLabel("Alamat"));
        form.add(txtAlamat);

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
        model.addColumn("Alamat");

        table = new JTable(model);

        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bawah = new JPanel();

        bawah.add(btnHapus);
        bawah.add(btnCari);

        add(bawah, BorderLayout.SOUTH);

        loadData();

        btnTambah.addActionListener(e -> tambahPelanggan());
        btnUbah.addActionListener(e -> ubahPelanggan());
        btnHapus.addActionListener(e -> hapusPelanggan());
        btnCari.addActionListener(e -> cariData());

        table.getSelectionModel().addListSelectionListener(e -> {

            int row = table.getSelectedRow();

            if (row != -1) {

                txtId.setText(model.getValueAt(row,0).toString());
                txtNama.setText(model.getValueAt(row,1).toString());
                txtAlamat.setText(model.getValueAt(row,2).toString());
            }
        });
    }

    private void loadData() {

        model.setRowCount(0);

        try (Connection conn = KoneksiDB.getConnection()) {

            Statement st = conn.createStatement();

            ResultSet rs = st.executeQuery(
                    "SELECT * FROM pelanggan");

            while (rs.next()) {

                model.addRow(new Object[]{

                        rs.getInt("id_pelanggan"),
                        rs.getString("nama_pelanggan"),
                        rs.getString("alamat")
                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Gagal load data");
        }
    }

    private void tambahPelanggan() {

        try (Connection conn = KoneksiDB.getConnection()) {

            String sql =
                    "INSERT INTO pelanggan(nama_pelanggan,alamat) VALUES(?,?)";

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setString(1, txtNama.getText());
            pst.setString(2, txtAlamat.getText());

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Pelanggan berhasil ditambahkan");

            loadData();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Gagal tambah");
        }
    }

    private void ubahPelanggan() {

        try (Connection conn = KoneksiDB.getConnection()) {

            String sql =
                    "UPDATE pelanggan SET nama_pelanggan=?, alamat=? WHERE id_pelanggan=?";

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setString(1, txtNama.getText());
            pst.setString(2, txtAlamat.getText());
            pst.setInt(3,
                    Integer.parseInt(txtId.getText()));

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Pelanggan berhasil diubah");

            loadData();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Gagal ubah");
        }
    }

    private void hapusPelanggan() {

        try (Connection conn = KoneksiDB.getConnection()) {

            String sql =
                    "DELETE FROM pelanggan WHERE id_pelanggan=?";

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setInt(1,
                    Integer.parseInt(txtId.getText()));

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Pelanggan berhasil dihapus");

            loadData();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Gagal hapus");
        }
    }

    private void cariData() {

        model.setRowCount(0);

        try (Connection conn = KoneksiDB.getConnection()) {

            String sql =
                    "SELECT * FROM pelanggan WHERE nama_pelanggan LIKE ?";

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setString(1,
                    "%" + txtCari.getText() + "%");

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{

                        rs.getInt("id_pelanggan"),
                        rs.getString("nama_pelanggan"),
                        rs.getString("alamat")
                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Gagal cari");
        }
    }
}