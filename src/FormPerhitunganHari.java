/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

 import java.time.*;
 import javax.swing.*;
 
 /**
  *
  * @author lenovo
  */
 public class FormPerhitunganHari extends javax.swing.JFrame {
 
     /**
      * Creates new form FormPerhitunganHari
      */
     public FormPerhitunganHari() {
         initComponents();
         setTitle("Aplikasi Perhitungan Hari");
         setLocationRelativeTo(null);
         initCustomComponents();
     }
 
     // Inisialisasi tambahan di luar GUI Builder
     private void initCustomComponents() {
         // Ubah label agar lebih informatif
         lblJudul.setText("APLIKASI PERHITUNGAN HARI");
         lblBulan.setText("Pilih Bulan:");
         lblTahun.setText("Masukkan Tahun:");
         lblTambahan.setText("Informasi tambahan akan tampil di sini.");
 
         // Isi combo box bulan
         cmbBulan.setModel(new javax.swing.DefaultComboBoxModel<>(
                 new String[]{"Januari", "Februari", "Maret", "April", "Mei", "Juni",
                         "Juli", "Agustus", "September", "Oktober", "November", "Desember"}));
 
         // Atur nilai awal spinner tahun
         SpnTahun.setValue(2025);
 
         // Event tombol Hitung
         btnHitung.addActionListener(e -> hitungHari());
 
         // Event tombol Reset
         btnReset.addActionListener(e -> resetForm());
     }
 
     // Fungsi utama perhitungan jumlah hari
     private void hitungHari() {
         try {
             int bulan = cmbBulan.getSelectedIndex() + 1;
             int tahun = (int) SpnTahun.getValue();
 
             YearMonth ym = YearMonth.of(tahun, bulan);
             int jumlahHari = ym.lengthOfMonth();
             LocalDate hariPertama = ym.atDay(1);
             LocalDate hariTerakhir = ym.atEndOfMonth();
 
             TxtHasil.setText(""); // Kosongkan hasil dulu
             TxtHasil.append("Jumlah hari dalam " + cmbBulan.getSelectedItem() + " " + tahun + " : " + jumlahHari + " hari\n");
             TxtHasil.append("Hari pertama: " + hariPertama.getDayOfWeek() + "\n");
             TxtHasil.append("Hari terakhir: " + hariTerakhir.getDayOfWeek() + "\n");
 
             // Tahun kabisat?
             if (Year.isLeap(tahun)) {
                 lblTambahan.setText("Tahun " + tahun + " adalah tahun kabisat.");
             } else {
                 lblTambahan.setText("Tahun " + tahun + " bukan tahun kabisat.");
             }
 
         } catch (Exception ex) {
             JOptionPane.showMessageDialog(this, "Terjadi kesalahan input: " + ex.getMessage(),
                     "Error", JOptionPane.ERROR_MESSAGE);
         }
     }
 
     // Fungsi reset
     private void resetForm() {
         cmbBulan.setSelectedIndex(0);
         SpnTahun.setValue(2025);
         TxtHasil.setText("");
         lblTambahan.setText("Informasi tambahan akan tampil di sini.");
     }
 
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblJudul = new java.awt.Label();
        lblBulan = new java.awt.Label();
        lblTahun = new java.awt.Label();
        lblTambahan = new java.awt.Label();
        cmbBulan = new javax.swing.JComboBox<>();
        SpnTahun = new javax.swing.JSpinner();
        btnHitung = new java.awt.Button();
        btnReset = new java.awt.Button();
        TxtHasil = new java.awt.TextArea();
        scroll = new javax.swing.JScrollPane();
        Kalender = new com.toedter.calendar.JCalendar();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblJudul.setText("label1");

        lblBulan.setText("label2");

        lblTahun.setText("label3");

        lblTambahan.setText("label4");

        cmbBulan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        btnHitung.setLabel("button1");

        btnReset.setLabel("button2");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(btnHitung, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblBulan, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbBulan, 0, 99, Short.MAX_VALUE))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(19, 19, 19)
                                .addComponent(lblTahun, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(SpnTahun, javax.swing.GroupLayout.DEFAULT_SIZE, 99, Short.MAX_VALUE)
                                    .addComponent(btnReset, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblTambahan, javax.swing.GroupLayout.PREFERRED_SIZE, 209, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(TxtHasil, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(scroll)
                            .addComponent(Kalender, javax.swing.GroupLayout.DEFAULT_SIZE, 398, Short.MAX_VALUE))
                        .addGap(0, 0, Short.MAX_VALUE))))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addComponent(lblJudul, javax.swing.GroupLayout.PREFERRED_SIZE, 217, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 202, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblJudul, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblBulan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTahun, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTambahan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbBulan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(SpnTahun, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnHitung, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24)
                .addComponent(TxtHasil, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addComponent(scroll, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39)
                .addComponent(Kalender, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(53, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(23, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(22, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
 
 
     public static void main(String args[]) {
         java.awt.EventQueue.invokeLater(() -> {
             new FormPerhitunganHari().setVisible(true);
         });
     }
 
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.toedter.calendar.JCalendar Kalender;
    private javax.swing.JSpinner SpnTahun;
    private java.awt.TextArea TxtHasil;
    private java.awt.Button btnHitung;
    private java.awt.Button btnReset;
    private javax.swing.JComboBox<String> cmbBulan;
    private javax.swing.JPanel jPanel1;
    private java.awt.Label lblBulan;
    private java.awt.Label lblJudul;
    private java.awt.Label lblTahun;
    private java.awt.Label lblTambahan;
    private javax.swing.JScrollPane scroll;
    // End of variables declaration//GEN-END:variables
 }
