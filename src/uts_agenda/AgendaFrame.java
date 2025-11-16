// FULL CODE — DESAIN PALING AWAL (simple, tanpa perubahan UI modern)
package uts_agenda;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import com.toedter.calendar.JDateChooser;
import java.io.*;

public class AgendaFrame extends JFrame {

    private JTextField txtAgenda;
    private JTextArea txtDeskripsi;
    private JTextField txtLokasi;
    private JDateChooser tanggalChooser;
    private JTable table;
    private DefaultTableModel model;

    private JButton btnTambah, btnUpdate, btnHapus, btnExport, btnImport;

    public AgendaFrame() {
        setTitle("Agenda App");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ================= PANEL INPUT (DESAIN AWAL) =================
        JPanel panelInput = new JPanel(new GridLayout(5, 2, 10, 10));
        panelInput.setBackground(new Color(230,230,230));
        panelInput.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JLabel lblAgenda = new JLabel("Agenda:");
        txtAgenda = new JTextField();

        JLabel lblDeskripsi = new JLabel("Deskripsi:");
        txtDeskripsi = new JTextArea(3, 20);

        JLabel lblLokasi = new JLabel("Lokasi:");
        txtLokasi = new JTextField();

        JLabel lblTanggal = new JLabel("Tanggal:");
        tanggalChooser = new JDateChooser();

        panelInput.add(lblAgenda); panelInput.add(txtAgenda);
        panelInput.add(lblDeskripsi); panelInput.add(new JScrollPane(txtDeskripsi));
        panelInput.add(lblLokasi); panelInput.add(txtLokasi);
        panelInput.add(lblTanggal); panelInput.add(tanggalChooser);

        add(panelInput, BorderLayout.WEST);

        // ================= BUTTON PANEL (ASLI DI ATAS) =================
        JPanel panelButton = new JPanel(new GridLayout(1, 5, 10, 10));
        panelButton.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        btnTambah = new JButton("Tambah");
        btnUpdate = new JButton("Update");
        btnHapus = new JButton("Hapus");
        btnExport = new JButton("Export");
        btnImport = new JButton("Import");

        panelButton.add(btnTambah);
        panelButton.add(btnUpdate);
        panelButton.add(btnHapus);
        panelButton.add(btnExport);
        panelButton.add(btnImport);

        add(panelButton, BorderLayout.NORTH);

        // ================= TABLE =================
        model = new DefaultTableModel(new String[]{"Agenda", "Deskripsi", "Lokasi", "Tanggal"}, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // ================= ACTION =================
        btnTambah.addActionListener(e -> tambahData());
        btnUpdate.addActionListener(e -> updateData());
        btnHapus.addActionListener(e -> hapusData());

        btnExport.addActionListener(e -> exportData());
        btnImport.addActionListener(e -> importData());
    }

    // ================= CRUD =================
    private void tambahData() {
        model.addRow(new Object[]{
            txtAgenda.getText(),
            txtDeskripsi.getText(),
            txtLokasi.getText(),
            tanggalChooser.getDate()
        });
    }

    private void updateData() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            model.setValueAt(txtAgenda.getText(), row, 0);
            model.setValueAt(txtDeskripsi.getText(), row, 1);
            model.setValueAt(txtLokasi.getText(), row, 2);
            model.setValueAt(tanggalChooser.getDate(), row, 3);
        }
    }

    private void hapusData() {
        int row = table.getSelectedRow();
        if (row >= 0) model.removeRow(row);
    }

    // ================= EXPORT / IMPORT (Kembali seperti awal tapi FIX) =================

    private void exportData() {
        try {
            JFileChooser chooser = new JFileChooser();
            chooser.setDialogTitle("Pilih lokasi untuk menyimpan file");
            chooser.setSelectedFile(new File("agenda.csv"));

            int result = chooser.showSaveDialog(this);
            if (result != JFileChooser.APPROVE_OPTION) return;

            FileWriter fw = new FileWriter(chooser.getSelectedFile());

            for (int i = 0; i < model.getRowCount(); i++) {
                fw.write(
                    model.getValueAt(i,0) + "," +
                    model.getValueAt(i,1) + "," +
                    model.getValueAt(i,2) + "," +
                    model.getValueAt(i,3) + "\n"
                );
            }
            fw.close();
            JOptionPane.showMessageDialog(this, "Export berhasil disimpan!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Export gagal! " + e.getMessage());
        }
    }

    private void importData() {
        try {
            JFileChooser chooser = new JFileChooser();
            chooser.setDialogTitle("Pilih file CSV");

            int result = chooser.showOpenDialog(this);
            if (result != JFileChooser.APPROVE_OPTION) return;

            BufferedReader br = new BufferedReader(new FileReader(chooser.getSelectedFile()));
            String line;
            model.setRowCount(0);

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                model.addRow(data);
            }
            br.close();

            JOptionPane.showMessageDialog(this, "Import berhasil!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Import gagal! " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AgendaFrame().setVisible(true));
    }
}