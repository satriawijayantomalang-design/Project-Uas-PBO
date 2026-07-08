/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aplikasihotel;

import java.awt.Color;
import java.awt.Font;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FormTamu extends javax.swing.JFrame {

    public FormTamu() {
        initComponents();
        this.setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(24, 30, 54));
        load_table();
    }

    private void load_table() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID Tamu");
        model.addColumn("NIK");
        model.addColumn("Nama Tamu");
        model.addColumn("No. Telp");
        
        try {
            String sql = "SELECT id_tamu, nik, nama_tamu, no_telp FROM tamu";
            Connection conn = AplikasiHotel.configDB();
            Statement stm = conn.createStatement();
            ResultSet res = stm.executeQuery(sql);
            
            while(res.next()){
                model.addRow(new Object[]{
                    res.getInt("id_tamu"), 
                    res.getString("nik"), 
                    res.getString("nama_tamu"), 
                    res.getString("no_telp")
                });
            }
            tableTamu.setModel(model);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void initComponents() {
        txtNik = new javax.swing.JTextField();
        txtNama = new javax.swing.JTextField(); 
        txtTelp = new javax.swing.JTextField();
        btnSimpan = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnKembali = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableTamu = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabelTitle = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Sistem Hotel - Data Tamu");

        jLabelTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        jLabelTitle.setForeground(Color.WHITE);
        jLabelTitle.setText("KELOLA DATA PENGUNJUNG/TAMU");

        jLabel1.setFont(new Font("Segoe UI", Font.BOLD, 13));
        jLabel1.setForeground(Color.WHITE);
        jLabel1.setText("NIK KTP");
        
        jLabel2.setFont(new Font("Segoe UI", Font.BOLD, 13));
        jLabel2.setForeground(Color.WHITE);
        jLabel2.setText("Nama Lengkap");
        
        jLabel3.setFont(new Font("Segoe UI", Font.BOLD, 13));
        jLabel3.setForeground(Color.WHITE);
        jLabel3.setText("No. Telepon");

        txtNik.setBackground(new Color(46, 51, 73));
        txtNik.setForeground(Color.WHITE);
        txtNik.setCaretColor(Color.WHITE);
        txtNik.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtNik.setBorder(javax.swing.BorderFactory.createLineBorder(new Color(100, 110, 133), 1));

        txtNama.setBackground(new Color(46, 51, 73));
        txtNama.setForeground(Color.WHITE);
        txtNama.setCaretColor(Color.WHITE);
        txtNama.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtNama.setBorder(javax.swing.BorderFactory.createLineBorder(new Color(100, 110, 133), 1));
        
        txtTelp.setBackground(new Color(46, 51, 73));
        txtTelp.setForeground(Color.WHITE);
        txtTelp.setCaretColor(Color.WHITE);
        txtTelp.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtTelp.setBorder(javax.swing.BorderFactory.createLineBorder(new Color(100, 110, 133), 1));

        btnSimpan.setBackground(new Color(42, 187, 155));
        btnSimpan.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnSimpan.setForeground(Color.WHITE);
        btnSimpan.setText("Simpan");
        btnSimpan.setBorderPainted(false);
        btnSimpan.setFocusPainted(false);

        btnEdit.setBackground(new Color(241, 196, 15));
        btnEdit.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnEdit.setForeground(Color.BLACK);
        btnEdit.setText("Edit");
        btnEdit.setBorderPainted(false);
        btnEdit.setFocusPainted(false);

        btnHapus.setBackground(new Color(231, 76, 60));
        btnHapus.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnHapus.setForeground(Color.WHITE);
        btnHapus.setText("Hapus");
        btnHapus.setBorderPainted(false);
        btnHapus.setFocusPainted(false);

        btnKembali.setBackground(new Color(24, 50, 100));
        btnKembali.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnKembali.setForeground(Color.WHITE);
        btnKembali.setText("<< Kembali ke Data Kamar");
        btnKembali.setBorderPainted(false); 
        btnKembali.setFocusPainted(false);  

        tableTamu.setBackground(new Color(46, 51, 73));
        tableTamu.setForeground(Color.WHITE);
        tableTamu.setGridColor(new Color(24, 30, 54));
        tableTamu.setRowHeight(22);
        tableTamu.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        btnSimpan.addActionListener(evt -> btnSimpanActionPerformed(evt));
        btnEdit.addActionListener(evt -> btnEditActionPerformed(evt));
        btnHapus.addActionListener(evt -> btnHapusActionPerformed(evt));
        btnKembali.addActionListener(evt -> btnKembaliActionPerformed(evt));
        
        tableTamu.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableTamuMouseClicked(evt);
            }
        });
        
        jScrollPane1.setViewportView(tableTamu);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabelTitle)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 500, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3))
                        .addGap(20, 20, 20)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(txtNik)
                            .addComponent(txtNama)
                            .addComponent(txtTelp)
                            .addComponent(btnKembali, javax.swing.GroupLayout.DEFAULT_SIZE, 340, Short.MAX_VALUE))))
                .addContainerGap(30, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jLabelTitle)
                .addGap(20, 20, 20)
                .addComponent(btnKembali, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtNik, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtTelp, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(30, Short.MAX_VALUE))
        );
        pack();
    }

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String sql = "INSERT INTO tamu (nik, nama_tamu, no_telp) VALUES (?, ?, ?)";
            Connection conn = AplikasiHotel.configDB();
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, txtNik.getText());
            pst.setString(2, txtNama.getText());
            pst.setString(3, txtTelp.getText());
            pst.execute();
            
            JOptionPane.showMessageDialog(null, "Data Tamu Berhasil Disimpan");
            load_table();
            txtNik.setText("");
            txtNama.setText("");
            txtTelp.setText("");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal Simpan: " + e.getMessage());
        }
    }

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int row = tableTamu.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Pilih data di dalam tabel terlebih dahulu!");
                return;
            }
            String idTamu = tableTamu.getValueAt(row, 0).toString();

            String sql = "UPDATE tamu SET nik=?, nama_tamu=?, no_telp=? WHERE id_tamu=?";
            Connection conn = AplikasiHotel.configDB();
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, txtNik.getText());
            pst.setString(2, txtNama.getText());
            pst.setString(3, txtTelp.getText());
            pst.setString(4, idTamu);
            pst.execute();
            
            JOptionPane.showMessageDialog(null, "Data Tamu Berhasil Diubah");
            load_table();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal Edit: " + e.getMessage());
        }
    }

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int row = tableTamu.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Pilih data di dalam tabel terlebih dahulu!");
                return;
            }
            String idTamu = tableTamu.getValueAt(row, 0).toString();

            String sql = "DELETE FROM tamu WHERE id_tamu=?";
            Connection conn = AplikasiHotel.configDB();
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, idTamu);
            pst.execute();
            
            JOptionPane.showMessageDialog(null, "Data Tamu Berhasil Dihapus");
            load_table();
            txtNik.setText("");
            txtNama.setText("");
            txtTelp.setText("");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal Hapus: " + e.getMessage());
        }
    }

    private void tableTamuMouseClicked(java.awt.event.MouseEvent evt) {
        int row = tableTamu.getSelectedRow();
        txtNik.setText(tableTamu.getValueAt(row, 1).toString());
        txtNama.setText(tableTamu.getValueAt(row, 2).toString());
        txtTelp.setText(tableTamu.getValueAt(row, 3).toString());
    }

    private void btnKembaliActionPerformed(java.awt.event.ActionEvent evt) {
        new FormKamar().setVisible(true);
        this.dispose();
    }

    private javax.swing.JButton btnKembali;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnHapus;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabelTitle;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tableTamu;
    private javax.swing.JTextField txtTelp;
    private javax.swing.JTextField txtNik;
    private javax.swing.JTextField txtNama;
}
