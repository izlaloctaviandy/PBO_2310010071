package frame;

import configdb.tabel_blok;
import javax.swing.JOptionPane;

public class frameblok extends javax.swing.JFrame {

    tabel_blok mycode;

    public frameblok() {
        initComponents();
        this.setLocationRelativeTo(null);
        mycode = new tabel_blok();
        mycode.tampilDatablok(tabelBlok, "SELECT * FROM blok");
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtIdBlok = new javax.swing.JTextField();
        txtIdPerkebunan = new javax.swing.JTextField();
        txtKodeBlok = new javax.swing.JTextField();
        txtLuas = new javax.swing.JTextField();
        txtJumlahPohon = new javax.swing.JTextField();
        txtUsia = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelBlok = new javax.swing.JTable();
        btnTambah = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnBersih = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        txtCari = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Data Blok");

        jLabel1.setText("DATA BLOK");

        jLabel2.setText("ID Blok");
        jLabel3.setText("ID Perkebunan");
        jLabel4.setText("Kode Blok");
        jLabel5.setText("Luas (Ha)");
        jLabel6.setText("Jumlah Pohon");

        javax.swing.JLabel jLabelUsia = new javax.swing.JLabel("Usia Rata-rata (Th)");

        tabelBlok.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {}
        ));
        tabelBlok.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabelBlokMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tabelBlok);

        btnTambah.setText("Tambah");
        btnTambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahActionPerformed(evt);
            }
        });

        btnUbah.setText("Ubah");
        btnUbah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUbahActionPerformed(evt);
            }
        });

        btnHapus.setText("Hapus");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        btnBersih.setText("Bersih");
        btnBersih.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBersihActionPerformed(evt);
            }
        });

        jLabel7.setText("Cari");

        txtCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtCariKeyReleased(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6)
                            .addComponent(jLabelUsia))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtIdBlok)
                            .addComponent(txtIdPerkebunan)
                            .addComponent(txtKodeBlok)
                            .addComponent(txtLuas)
                            .addComponent(txtJumlahPohon)
                            .addComponent(txtUsia)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnTambah)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnUbah)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnHapus)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnBersih)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 150, Short.MAX_VALUE)
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel7)
                    .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtIdBlok, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtIdPerkebunan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtKodeBlok, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtLuas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtJumlahPohon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelUsia)
                    .addComponent(txtUsia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTambah)
                    .addComponent(btnUbah)
                    .addComponent(btnHapus)
                    .addComponent(btnBersih))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                .addGap(15, 15, 15))
        );

        pack();
    }

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {                                          
        try {
            mycode.simpanblok02(
                txtIdBlok.getText(),
                txtIdPerkebunan.getText(),
                txtKodeBlok.getText(),
                txtLuas.getText(),
                txtJumlahPohon.getText(),
                txtUsia.getText()
            );
            mycode.tampilDatablok(tabelBlok, "SELECT * FROM blok");
        } catch (Exception e) {
        }
    }                                         

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {                                        
        try {
            mycode.ubahblok(
                txtIdBlok.getText(),
                txtIdPerkebunan.getText(),
                txtKodeBlok.getText(),
                txtLuas.getText(),
                txtJumlahPohon.getText(),
                txtUsia.getText()
            );
            mycode.tampilDatablok(tabelBlok, "SELECT * FROM blok");
        } catch (Exception e) {
        }
    }                                       

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {                                         
        try {
            mycode.hapusblok(txtIdBlok.getText());
            mycode.tampilDatablok(tabelBlok, "SELECT * FROM blok");
            bersihForm();
        } catch (Exception e) {
        }
    }                                        

    private void btnBersihActionPerformed(java.awt.event.ActionEvent evt) {                                          
        bersihForm();
    }                                         

    private void txtCariKeyReleased(java.awt.event.KeyEvent evt) {                                    
        String c = txtCari.getText();
        String cari = "SELECT * FROM blok WHERE "
                + "id_blok LIKE '%"+c+"%'"
                + " OR id_perkebunan LIKE '%"+c+"%'"
                + " OR kode_blok LIKE '%"+c+"%'";
        mycode.tampilDatablok(tabelBlok, cari);
    }                                   

    private void tabelBlokMouseClicked(java.awt.event.MouseEvent evt) {                                       
        int baris = tabelBlok.getSelectedRow();
        if (baris != -1) {
            txtIdBlok.setText(tabelBlok.getValueAt(baris, 0).toString());
            txtIdPerkebunan.setText(tabelBlok.getValueAt(baris, 1).toString());
            txtKodeBlok.setText(tabelBlok.getValueAt(baris, 2).toString());
            txtLuas.setText(tabelBlok.getValueAt(baris, 3).toString());
            txtJumlahPohon.setText(tabelBlok.getValueAt(baris, 4).toString());
            txtUsia.setText(tabelBlok.getValueAt(baris, 5).toString());
        }
    }                                      

    private void bersihForm() {
        txtIdBlok.setText("");
        txtIdPerkebunan.setText("");
        txtKodeBlok.setText("");
        txtLuas.setText("");
        txtJumlahPohon.setText("");
        txtUsia.setText("");
    }

    private javax.swing.JButton btnTambah;
    private javax.swing.JButton btnUbah;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnBersih;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tabelBlok;
    private javax.swing.JTextField txtIdBlok;
    private javax.swing.JTextField txtIdPerkebunan;
    private javax.swing.JTextField txtKodeBlok;
    private javax.swing.JTextField txtLuas;
    private javax.swing.JTextField txtJumlahPohon;
    private javax.swing.JTextField txtUsia;
    private javax.swing.JTextField txtCari;
}
