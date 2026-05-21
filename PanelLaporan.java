import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.FileOutputStream;
import java.sql.*;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

public class PanelLaporan extends JPanel {

    JTable table;

    DefaultTableModel model;

    JButton btnExport;

    public PanelLaporan() {

        setLayout(new BorderLayout());

        model = new DefaultTableModel();

        model.addColumn("Tanggal");
        model.addColumn("Pelanggan");
        model.addColumn("Menu");
        model.addColumn("Jumlah");

        table = new JTable(model);

        add(new JScrollPane(table), BorderLayout.CENTER);

        btnExport = new JButton("Export PDF");

        add(btnExport, BorderLayout.SOUTH);

        loadData();

        btnExport.addActionListener(e -> exportPDF());
    }

    private void loadData() {

        model.setRowCount(0);

        try (Connection conn = KoneksiDB.getConnection()) {

            String sql =
                    "SELECT tanggal, nama_pelanggan, nama_menu, jumlah " +
                    "FROM pemesanan " +
                    "JOIN pelanggan ON pemesanan.id_pelanggan=pelanggan.id_pelanggan " +
                    "JOIN menu ON pemesanan.id_menu=menu.id_menu";

            Statement st = conn.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                model.addRow(new Object[]{

                        rs.getDate(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getInt(4)
                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Gagal load laporan");
        }
    }

    private void exportPDF() {

        try {

            String filename = "laporan_pemesanan.pdf";

            Document document = new Document();

            PdfWriter.getInstance(document,
                    new FileOutputStream(filename));

            document.open();

            document.add(
                    new Paragraph("Laporan Pemesanan"));

            document.add(
                    new Paragraph(" "));

            PdfPTable pdfTable =
                    new PdfPTable(table.getColumnCount());

            for (int i = 0;
                 i < table.getColumnCount();
                 i++) {

                pdfTable.addCell(
                        table.getColumnName(i));
            }

            for (int rows = 0;
                 rows < table.getRowCount();
                 rows++) {

                for (int cols = 0;
                     cols < table.getColumnCount();
                     cols++) {

                    pdfTable.addCell(
                            table.getModel()
                                    .getValueAt(rows, cols)
                                    .toString());
                }
            }

            document.add(pdfTable);

            document.close();

            JOptionPane.showMessageDialog(this,
                    "PDF berhasil dibuat");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Gagal export PDF");
        }
    }
}