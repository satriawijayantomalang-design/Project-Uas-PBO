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

public class FormKamar extends javax.swing.JFrame {

    public FormKamar() {
        initComponents();
        this.setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(24, 30, 54));
        load_table();
    }

    private void load_table() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID Kamar");
        model.addColumn("Nomor Kamar");
        model.addColumn("Tipe Kamar");
        model.addColumn("Harga/Malam");
        
        try {
            String sql = "SELECT id_kamar, nomor_kamar, tipe_kamar, harga_per_malam FROM kamar";
            Connection conn = AplikasiHotel.configDB();
            Statement stm = conn.createStatement();
            ResultSet res = stm.executeQuery(sql);
            
            while(res.next()){
                model.addRow(new Object[]{
                    res.getInt("id_kamar"), 
                    res.getString("nomor_kamar"), 
                    res.getString("tipe_kamar"), 
                    res.getString("harga_per_malam")
                });
            }
            tableKamar.setModel(model);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void initComponents() {

        txtNomor = new javax.swing.JTextField();
        txtTipe = new javax.swing.JTextField();
        txtHarga = new javax.swing.JTextField();
        btnTambah = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnKeluar = new javax.swing.JButton();
        btnKeTamu = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableKamar = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabelTitle = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Sistem Hotel - Data Kamar");

        jLabelTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        jLabelTitle.setForeground(Color.WHITE);
        jLabelTitle.setText("KELOLA DATA KAMAR HOTEL");

        jLabel1.setFont(new Font("Segoe UI", Font.BOLD, 13));
        jLabel1.setForeground(Color.WHITE);
        jLabel1.setText("Nomor Kamar");
        
        jLabel2.setFont(new Font("Segoe UI", Font.BOLD, 13));
        jLabel2.setForeground(Color.WHITE);
        jLabel2.setText("Tipe Kamar");
        
        jLabel3.setFont(new Font("Segoe UI", Font.BOLD, 13));
        jLabel3.setForeground(Color.WHITE);
        jLabel3.setText("Harga/Malam");

        txtNomor.setBackground(new Color(46, 51, 73));
        txtNomor.setForeground(Color.WHITE);
        txtNomor.setCaretColor(Color.WHITE);
        txtNomor.setBorder(javax.swing.BorderFactory.createLineBorder(new Color(100, 110, 133), 1));

        txtTipe.setBackground(new Color(46, 51, 73));
        txtTipe.setForeground(Color.WHITE);
        txtTipe.setCaretColor(Color.WHITE);
        txtTipe.setBorder(javax.swing.BorderFactory.createLineBorder(new Color(100, 110, 133), 1));

        txtHarga.setBackground(new Color(46, 51, 73));
        txtHarga.setForeground(Color.WHITE);
        txtHarga.setCaretColor(Color.WHITE);
        txtHarga.setBorder(javax.swing.BorderFactory.createLineBorder(new Color(100, 110, 133), 1));

        btnTambah.setBackground(new Color(42, 187, 155));
        btnTambah.setForeground(Color.WHITE);
        btnTambah.setText("Simpan");
        btnTambah.setBorderPainted(false);
        btnTambah.setFocusPainted(false);

        btnEdit.setBackground(new Color(241, 196, 15));
        btnEdit.setForeground(Color.BLACK);
        btnEdit.setText("Edit");
        btnEdit.setBorderPainted(false);
        btnEdit.setFocusPainted(false);

        btnHapus.setBackground(new Color(231, 76, 60));
        btnHapus.setForeground(Color.WHITE);
        btnHapus.setText("Hapus");
        btnHapus.setBorderPainted(false);
        btnHapus.setFocusPainted(false);

        btnKeluar.setBackground(new Color(108, 122, 137));
        btnKeluar.setForeground(Color.WHITE);
        btnKeluar.setText("Keluar");
        btnKeluar.setBorderPainted(false);
        btnKeluar.setFocusPainted(false);

        btnKeTamu.setBackground(new Color(24, 50, 100));
        btnKeTamu.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnKeTamu.setForeground(Color.WHITE);
        btnKeTamu.setText("Buka Menu Data Tamu >>");
        btnKeTamu.setBorderPainted(false); 
        btnKeTamu.setFocusPainted(false);  

        tableKamar.setBackground(new Color(46, 51, 73));
        tableKamar.setForeground(Color.WHITE);
        tableKamar.setGridColor(new Color(24, 30, 54));
        tableKamar.setRowHeight(22);
        
        btnTambah.addActionListener(evt -> btnTambahActionPerformed(evt));
        btnEdit.addActionListener(evt -> btnEditActionPerformed(evt));
        btnHapus.addActionListener(evt -> btnHapusActionPerformed(evt));
        btnKeluar.addActionListener(evt -> btnKeluarActionPerformed(evt));
        btnKeTamu.addActionListener(evt -> btnKeTamuActionPerformed(evt));
        tableKamar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableKamarMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tableKamar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabelTitle)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 480, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3))
                        .addGap(30, 30, 30)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnTambah, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnKeluar, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(txtNomor)
                            .addComponent(txtTipe)
                            .addComponent(txtHarga)
                            .addComponent(btnKeTamu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(30, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jLabelTitle)
                .addGap(20, 20, 20)
                .addComponent(btnKeTamu, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtNomor, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtTipe, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtHarga, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTambah, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnKeluar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(30, Short.MAX_VALUE))
        );
        pack();
    }                       

    private void btnKeTamuActionPerformed(java.awt.event.ActionEvent evt) {
        new FormTamu().setVisible(true);
        this.dispose();
    }

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {                                          
        try {
            String sql = "INSERT INTO kamar (nomor_kamar, tipe_kamar, harga_per_malam) VALUES (?, ?, ?)";
            Connection conn = AplikasiHotel.configDB();
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, txtNomor.getText());
            pst.setString(2, txtTipe.getText());
            pst.setDouble(3, Double.parseDouble(txtHarga.getText()));
            pst.execute();
            JOptionPane.showMessageDialog(null, "Data Kamar Berhasil Disimpan"); 
            load_table();
            txtNomor.setText("");
            txtTipe.setText("");
            txtHarga.setText("");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }                                         

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {                                        
        try {
            int row = tableKamar.getSelectedRow();
            String id = tableKamar.getValueAt(row, 0).toString();
            String sql = "UPDATE kamar SET nomor_kamar=?, tipe_kamar=?, harga_per_malam=? WHERE id_kamar=?";
            Connection conn = AplikasiHotel.configDB();
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, txtNomor.getText());
            pst.setString(2, txtTipe.getText());
            pst.setDouble(3, Double.parseDouble(txtHarga.getText()));
            pst.setString(4, id);
            pst.execute();
            JOptionPane.showMessageDialog(null, "Data Kamar Berhasil Diubah");
            load_table();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }                                       

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {                                         
        try {
            int row = tableKamar.getSelectedRow();
            String id = tableKamar.getValueAt(row, 0).toString();
            String sql = "DELETE FROM kamar WHERE id_kamar=?";
            Connection conn = AplikasiHotel.configDB();
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, id);
            pst.execute();
            JOptionPane.showMessageDialog(null, "Data Kamar Berhasil Dihapus");
            load_table();
            txtNomor.setText("");
            txtTipe.setText("");
            txtHarga.setText("");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }                                        

    private void btnKeluarActionPerformed(java.awt.event.ActionEvent evt) {                                          
        System.exit(0);
    }                                         

    private void tableKamarMouseClicked(java.awt.event.MouseEvent evt) {                                       
        int row = tableKamar.getSelectedRow();
        txtNomor.setText(tableKamar.getValueAt(row, 1).toString());
        txtTipe.setText(tableKamar.getValueAt(row, 2).toString());
        txtHarga.setText(tableKamar.getValueAt(row, 3).toString());
    }                                      

    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnKeluar;
    private javax.swing.JButton btnTambah;
    private javax.swing.JButton btnKeTamu;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabelTitle;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tableKamar;
    private javax.swing.JTextField txtNomor;
    private javax.swing.JTextField txtTipe;
    private javax.swing.JTextField txtHarga;
}