package frame;

import configdb.tabel_pemupukan;
import javax.swing.*;
import java.awt.event.*;

public class framepemupukan extends JFrame {
    
    tabel_pemupukan mycode;
    
    private JTextField txtIdPem;
    private JTextField txtIdBlok;
    private JTextField txtTanggal;
    private JTextField txtJenisPupuk;
    private JTextField txtDosis;
    private JTextArea txtKeterangan;
    private JTextField txtCari;
    private JTable tabelPemupukan;
    
    private JButton btnTambah;
    private JButton btnUbah;
    private JButton btnHapus;
    private JButton btnBersih;
    
    public framepemupukan() {
        setTitle("Data Pemupukan");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(800, 600);
        setLayout(null);
        setLocationRelativeTo(null);
        
        initComponents();
        
        mycode = new tabel_pemupukan();
        mycode.tampilDatapemupukan(tabelPemupukan, "SELECT * FROM pemupukan");
    }
    
    private void initComponents() {
        JLabel lblTitle = new JLabel("DATA PEMUPUKAN");
        lblTitle.setBounds(330, 10, 200, 25);
        add(lblTitle);
        
        JLabel lblIdPem = new JLabel("ID Pemupukan");
        lblIdPem.setBounds(20, 50, 120, 20);
        add(lblIdPem);
        txtIdPem = new JTextField();
        txtIdPem.setBounds(150, 50, 150, 22);
        add(txtIdPem);
        
        JLabel lblIdBlok = new JLabel("ID Blok");
        lblIdBlok.setBounds(20, 80, 120, 20);
        add(lblIdBlok);
        txtIdBlok = new JTextField();
        txtIdBlok.setBounds(150, 80, 150, 22);
        add(txtIdBlok);
        
        JLabel lblTanggal = new JLabel("Tanggal (yyyy-MM-dd)");
        lblTanggal.setBounds(20, 110, 150, 20);
        add(lblTanggal);
        txtTanggal = new JTextField();
        txtTanggal.setBounds(180, 110, 120, 22);
        add(txtTanggal);
        
        JLabel lblJenisPupuk = new JLabel("Jenis Pupuk");
        lblJenisPupuk.setBounds(20, 140, 120, 20);
        add(lblJenisPupuk);
        txtJenisPupuk = new JTextField();
        txtJenisPupuk.setBounds(150, 140, 150, 22);
        add(txtJenisPupuk);
        
        JLabel lblDosis = new JLabel("Dosis (Kg/Ha)");
        lblDosis.setBounds(20, 170, 120, 20);
        add(lblDosis);
        txtDosis = new JTextField();
        txtDosis.setBounds(150, 170, 100, 22);
        add(txtDosis);
        
        JLabel lblKet = new JLabel("Keterangan");
        lblKet.setBounds(20, 200, 120, 20);
        add(lblKet);
        txtKeterangan = new JTextArea();
        JScrollPane spKet = new JScrollPane(txtKeterangan);
        spKet.setBounds(150, 200, 200, 70);
        add(spKet);
        
        btnTambah = new JButton("Tambah");
        btnTambah.setBounds(400, 50, 100, 25);
        add(btnTambah);
        
        btnUbah = new JButton("Ubah");
        btnUbah.setBounds(510, 50, 100, 25);
        add(btnUbah);
        
        btnHapus = new JButton("Hapus");
        btnHapus.setBounds(620, 50, 100, 25);
        add(btnHapus);
        
        btnBersih = new JButton("Bersih");
        btnBersih.setBounds(400, 80, 100, 25);
        add(btnBersih);
        
        JLabel lblCari = new JLabel("Cari");
        lblCari.setBounds(400, 120, 40, 20);
        add(lblCari);
        txtCari = new JTextField();
        txtCari.setBounds(440, 120, 280, 22);
        add(txtCari);
        
        tabelPemupukan = new JTable();
        JScrollPane spTabel = new JScrollPane(tabelPemupukan);
        spTabel.setBounds(20, 290, 740, 250);
        add(spTabel);
        
        // EVENT
        btnTambah.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tambahAction();
            }
        });
        
        btnUbah.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ubahAction();
            }
        });
        
        btnHapus.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hapusAction();
            }
        });
        
        btnBersih.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bersihForm();
            }
        });
        
        txtCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                cariAction();
            }
        });
        
        tabelPemupukan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabelKlikAction();
            }
        });
    }
    
    private void tambahAction() {
        try {
            mycode.simpanpemupukan02(
                txtIdPem.getText(),
                txtIdBlok.getText(),
                txtTanggal.getText(),
                txtJenisPupuk.getText(),
                txtDosis.getText(),
                txtKeterangan.getText()
            );
            mycode.tampilDatapemupukan(tabelPemupukan, "SELECT * FROM pemupukan");
        } catch (Exception e) {
        }
    }
    
    private void ubahAction() {
        try {
            mycode.ubahpemupukan(
                txtIdPem.getText(),
                txtIdBlok.getText(),
                txtTanggal.getText(),
                txtJenisPupuk.getText(),
                txtDosis.getText(),
                txtKeterangan.getText()
            );
            mycode.tampilDatapemupukan(tabelPemupukan, "SELECT * FROM pemupukan");
        } catch (Exception e) {
        }
    }
    
    private void hapusAction() {
        try {
            mycode.hapuspemupukan(txtIdPem.getText());
            mycode.tampilDatapemupukan(tabelPemupukan, "SELECT * FROM pemupukan");
            bersihForm();
        } catch (Exception e) {
        }
    }
    
    private void cariAction() {
        String c = txtCari.getText();
        String cari = "SELECT * FROM pemupukan WHERE "
                + "id_pemupukan LIKE '%"+c+"%'"
                + " OR id_blok LIKE '%"+c+"%'"
                + " OR jenis_pupuk LIKE '%"+c+"%'";
        mycode.tampilDatapemupukan(tabelPemupukan, cari);
    }
    
    private void tabelKlikAction() {
        int baris = tabelPemupukan.getSelectedRow();
        if (baris != -1) {
            txtIdPem.setText(tabelPemupukan.getValueAt(baris, 0).toString());
            txtIdBlok.setText(tabelPemupukan.getValueAt(baris, 1).toString());
            txtTanggal.setText(tabelPemupukan.getValueAt(baris, 2).toString());
            txtJenisPupuk.setText(tabelPemupukan.getValueAt(baris, 3).toString());
            txtDosis.setText(tabelPemupukan.getValueAt(baris, 4).toString());
            txtKeterangan.setText(tabelPemupukan.getValueAt(baris, 5).toString());
        }
    }
    
    private void bersihForm() {
        txtIdPem.setText("");
        txtIdBlok.setText("");
        txtTanggal.setText("");
        txtJenisPupuk.setText("");
        txtDosis.setText("");
        txtKeterangan.setText("");
    }
}
