import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.time.LocalDate;

public class PanelPemesanan extends JPanel {

    JComboBox<String> cbPelanggan, cbMenu;

    JTextField txtJumlah, txtCari;

    JTable table;
    DefaultTableModel model;

    public PanelPemesanan() {

        setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(5,2));

        cbPelanggan = new JComboBox<>();
        cbMenu = new JComboBox<>();

        txtJumlah = new JTextField();
        txtCari = new JTextField();

        form.add(new JLabel("Pilih Pelanggan"));
        form.add(cbPelanggan);

        form.add(new JLabel("Pilih Menu"));
        form.add(cbMenu);

        form.add(new JLabel("Jumlah"));
        form.add(txtJumlah);

        form.add(new JLabel("Cari Pelanggan"));
        form.add(txtCari);

        JButton btnSimpan = new JButton("Simpan");
        JButton btnCari = new JButton("Cari");

        form.add(btnSimpan);
        form.add(btnCari);

        add(form, BorderLayout.NORTH);

        model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Pelanggan");
        model.addColumn("Menu");
        model.addColumn("Jumlah");
        model.addColumn("Tanggal");

        table = new JTable(model);

        add(new JScrollPane(table), BorderLayout.CENTER);

        loadCombo();
        loadData();

        btnSimpan.addActionListener(e -> simpanPemesanan());
        btnCari.addActionListener(e -> cariData());
    }

    private void loadCombo() {

        try (Connection conn = KoneksiDB.getConnection()) {

            Statement st1 = conn.createStatement();

            ResultSet rs1 =
                    st1.executeQuery(
                            "SELECT * FROM pelanggan");

            while (rs1.next()) {

                cbPelanggan.addItem(
                        rs1.getString("nama_pelanggan"));
            }

            Statement st2 = conn.createStatement();

            ResultSet rs2 =
                    st2.executeQuery(
                            "SELECT * FROM menu");

            while (rs2.next()) {

                cbMenu.addItem(
                        rs2.getString("nama_menu"));
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    e.getMessage());
        }
    }

    private int getIdPelanggan(String nama) {

        int id = 0;

        try (Connection conn = KoneksiDB.getConnection()) {

            String sql =
                    "SELECT id_pelanggan FROM pelanggan WHERE nama_pelanggan=?";

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setString(1, nama);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                id = rs.getInt("id_pelanggan");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return id;
    }

    private int getIdMenu(String nama) {

        int id = 0;

        try (Connection conn = KoneksiDB.getConnection()) {

            String sql =
                    "SELECT id_menu FROM menu WHERE nama_menu=?";

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setString(1, nama);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                id = rs.getInt("id_menu");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return id;
    }

    private void simpanPemesanan() {

        String pelanggan =
                cbPelanggan.getSelectedItem().toString();

        String menu =
                cbMenu.getSelectedItem().toString();

        int jumlah =
                Integer.parseInt(txtJumlah.getText());

        LocalDate tanggal = LocalDate.now();

        int idPelanggan = getIdPelanggan(pelanggan);
        int idMenu = getIdMenu(menu);

        try (Connection conn = KoneksiDB.getConnection()) {

            String sql =
                    "INSERT INTO pemesanan(id_pelanggan,id_menu,jumlah,tanggal) VALUES(?,?,?,?)";

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setInt(1, idPelanggan);
            pst.setInt(2, idMenu);
            pst.setInt(3, jumlah);
            pst.setDate(4, Date.valueOf(tanggal));

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Pemesanan berhasil disimpan");

            loadData();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Gagal simpan");
        }
    }

    private void loadData() {

        model.setRowCount(0);

        try (Connection conn = KoneksiDB.getConnection()) {

            String sql =
                    "SELECT pemesanan.id_pemesanan, pelanggan.nama_pelanggan, menu.nama_menu, jumlah, tanggal " +
                    "FROM pemesanan " +
                    "JOIN pelanggan ON pemesanan.id_pelanggan=pelanggan.id_pelanggan " +
                    "JOIN menu ON pemesanan.id_menu=menu.id_menu";

            Statement st = conn.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                model.addRow(new Object[]{

                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getInt(4),
                        rs.getDate(5)
                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Gagal load data");
        }
    }

    private void cariData() {

        model.setRowCount(0);

        try (Connection conn = KoneksiDB.getConnection()) {

            String sql =
                    "SELECT pemesanan.id_pemesanan, pelanggan.nama_pelanggan, menu.nama_menu, jumlah, tanggal " +
                    "FROM pemesanan " +
                    "JOIN pelanggan ON pemesanan.id_pelanggan=pelanggan.id_pelanggan " +
                    "JOIN menu ON pemesanan.id_menu=menu.id_menu " +
                    "WHERE nama_pelanggan LIKE ?";

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setString(1,
                    "%" + txtCari.getText() + "%");

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{

                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getInt(4),
                        rs.getDate(5)
                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Gagal cari data");
        }
    }
}