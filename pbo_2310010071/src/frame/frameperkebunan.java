package frame;

import configdb.tabel_perkebunan;
import javax.swing.JOptionPane;

public class frameperkebunan extends javax.swing.JFrame {

    tabel_perkebunan mycode;

    public frameperkebunan() {
        initComponents();
        this.setLocationRelativeTo(null);
        mycode = new tabel_perkebunan();
        mycode.tampilDataperkebunan(tabelPerkebunan, "SELECT * FROM perkebunan");
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        txtNama = new javax.swing.JTextField();
        txtLokasi = new javax.swing.JTextField();
        txtLuas = new javax.swing.JTextField();
        txtJenisTanah = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtKeterangan = new javax.swing.JTextArea();
        jScrollPane2 = new javax.swing.JScrollPane();
        tabelPerkebunan = new javax.swing.JTable();
        btnTambah = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnBersih = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        txtCari = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Data Perkebunan");

        jLabel1.setText("DATA PERKEBUNAN");

        jLabel2.setText("ID Perkebunan");
        jLabel3.setText("Nama Perkebunan");
        jLabel4.setText("Lokasi");
        jLabel5.setText("Luas (Ha)");
        jLabel6.setText("Jenis Tanah");
        jLabel7.setText("Keterangan");

        txtKeterangan.setColumns(20);
        txtKeterangan.setRows(5);
        jScrollPane1.setViewportView(txtKeterangan);

        tabelPerkebunan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {}
        ));
        tabelPerkebunan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabelPerkebunanMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tabelPerkebunan);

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

        jLabel8.setText("Cari");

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
                    .addComponent(jScrollPane2)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNama)
                            .addComponent(txtLokasi)
                            .addComponent(txtLuas)
                            .addComponent(txtJenisTanah)
                            .addComponent(txtId)
                            .addComponent(jScrollPane1)))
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
                        .addComponent(jLabel8)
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
                    .addComponent(jLabel8)
                    .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtLokasi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtLuas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtJenisTanah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTambah)
                    .addComponent(btnUbah)
                    .addComponent(btnHapus)
                    .addComponent(btnBersih))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                .addGap(15, 15, 15))
        );

        pack();
    }

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {                                          
        try {
            if (txtId.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "ID perkebunan belum diisi");
                txtId.requestFocus();
            } else if (txtNama.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nama perkebunan belum diisi");
                txtNama.requestFocus();
            } else {
                mycode.simpanperkebunan02(
                    txtId.getText(),
                    txtNama.getText(),
                    txtLokasi.getText(),
                    txtLuas.getText(),
                    txtJenisTanah.getText(),
                    txtKeterangan.getText()
                );
                mycode.tampilDataperkebunan(tabelPerkebunan, "SELECT * FROM perkebunan");

                if (mycode.duplikasi == true) {
                    txtNama.setText(mycode.CEK_NAMA);
                    txtLokasi.setText(mycode.CEK_LOKASI);
                    txtJenisTanah.setText(mycode.CEK_JENIS_TANAH);
                }
            }
        } catch (Exception e) {
        }
    }                                         

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {                                        
        try {
            mycode.ubahperkebunan(
                txtId.getText(),
                txtNama.getText(),
                txtLokasi.getText(),
                txtLuas.getText(),
                txtJenisTanah.getText(),
                txtKeterangan.getText()
            );
            mycode.tampilDataperkebunan(tabelPerkebunan, "SELECT * FROM perkebunan");
        } catch (Exception e) {
        }
    }                                       

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {                                         
        try {
            mycode.hapusperkebunan(txtId.getText());
            mycode.tampilDataperkebunan(tabelPerkebunan, "SELECT * FROM perkebunan");
            bersihForm();
        } catch (Exception e) {
        }
    }                                        

    private void btnBersihActionPerformed(java.awt.event.ActionEvent evt) {                                          
        bersihForm();
    }                                         

    private void txtCariKeyReleased(java.awt.event.KeyEvent evt) {                                    
        String c = txtCari.getText();
        String cari = "SELECT * FROM perkebunan WHERE "
                + "id_perkebunan LIKE '%"+c+"%'"
                + " OR nama_perkebunan LIKE '%"+c+"%'"
                + " OR lokasi LIKE '%"+c+"%'"
                + " OR jenis_tanah LIKE '%"+c+"%'";
        mycode.tampilDataperkebunan(tabelPerkebunan, cari);
    }                                   

    private void tabelPerkebunanMouseClicked(java.awt.event.MouseEvent evt) {                                             
        int baris = tabelPerkebunan.getSelectedRow();
        if (baris != -1) {
            txtId.setText(tabelPerkebunan.getValueAt(baris, 0).toString());
            txtNama.setText(tabelPerkebunan.getValueAt(baris, 1).toString());
            txtLokasi.setText(tabelPerkebunan.getValueAt(baris, 2).toString());
            txtLuas.setText(tabelPerkebunan.getValueAt(baris, 3).toString());
            txtJenisTanah.setText(tabelPerkebunan.getValueAt(baris, 4).toString());
            txtKeterangan.setText(tabelPerkebunan.getValueAt(baris, 5).toString());
        }
    }                                            

    private void bersihForm() {
        txtId.setText("");
        txtNama.setText("");
        txtLokasi.setText("");
        txtLuas.setText("");
        txtJenisTanah.setText("");
        txtKeterangan.setText("");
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
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tabelPerkebunan;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtNama;
    private javax.swing.JTextField txtLokasi;
    private javax.swing.JTextField txtLuas;
    private javax.swing.JTextField txtJenisTanah;
    private javax.swing.JTextArea txtKeterangan;
    private javax.swing.JTextField txtCari;
}
