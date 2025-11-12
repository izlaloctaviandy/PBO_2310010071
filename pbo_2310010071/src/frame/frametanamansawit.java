package frame;

import configdb.tabel_tanaman_sawit;
import javax.swing.*;
import java.awt.event.*;

public class frametanamansawit extends JFrame {
    
    tabel_tanaman_sawit mycode;
    
    private JTextField txtIdTanaman;
    private JTextField txtIdBlok;
    private JTextField txtJenisBibit;
    private JTextField txtTahunTanam;
    private JTextArea txtKeterangan;
    private JTextField txtCari;
    private JTable tabelTanaman;
    
    private JButton btnTambah;
    private JButton btnUbah;
    private JButton btnHapus;
    private JButton btnBersih;
    
    public frametanamansawit() {
        setTitle("Data Tanaman Sawit");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(800, 600);
        setLayout(null);
        setLocationRelativeTo(null);
        
        initComponents();
        
        mycode = new tabel_tanaman_sawit();
        mycode.tampilDatatanaman(tabelTanaman, "SELECT * FROM tanaman_sawit");
    }
    
    private void initComponents() {
        JLabel lblTitle = new JLabel("DATA TANAMAN SAWIT");
        lblTitle.setBounds(320, 10, 200, 25);
        add(lblTitle);
        
        JLabel lblIdTanaman = new JLabel("ID Tanaman");
        lblIdTanaman.setBounds(20, 50, 120, 20);
        add(lblIdTanaman);
        txtIdTanaman = new JTextField();
        txtIdTanaman.setBounds(150, 50, 150, 22);
        add(txtIdTanaman);
        
        JLabel lblIdBlok = new JLabel("ID Blok");
        lblIdBlok.setBounds(20, 80, 120, 20);
        add(lblIdBlok);
        txtIdBlok = new JTextField();
        txtIdBlok.setBounds(150, 80, 150, 22);
        add(txtIdBlok);
        
        JLabel lblJenisBibit = new JLabel("Jenis Bibit");
        lblJenisBibit.setBounds(20, 110, 120, 20);
        add(lblJenisBibit);
        txtJenisBibit = new JTextField();
        txtJenisBibit.setBounds(150, 110, 200, 22);
        add(txtJenisBibit);
        
        JLabel lblTahunTanam = new JLabel("Tahun Tanam");
        lblTahunTanam.setBounds(20, 140, 120, 20);
        add(lblTahunTanam);
        txtTahunTanam = new JTextField();
        txtTahunTanam.setBounds(150, 140, 100, 22);
        add(txtTahunTanam);
        
        JLabel lblKeterangan = new JLabel("Keterangan");
        lblKeterangan.setBounds(20, 170, 120, 20);
        add(lblKeterangan);
        txtKeterangan = new JTextArea();
        JScrollPane spKet = new JScrollPane(txtKeterangan);
        spKet.setBounds(150, 170, 200, 70);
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
        
        tabelTanaman = new JTable();
        JScrollPane spTabel = new JScrollPane(tabelTanaman);
        spTabel.setBounds(20, 260, 740, 280);
        add(spTabel);
        
        // EVENT BUTTON & TABEL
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
        
        tabelTanaman.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabelKlikAction();
            }
        });
    }
    
    private void tambahAction() {
        try {
            mycode.simpantanaman02(
                txtIdTanaman.getText(),
                txtIdBlok.getText(),
                txtJenisBibit.getText(),
                txtTahunTanam.getText(),
                txtKeterangan.getText()
            );
            mycode.tampilDatatanaman(tabelTanaman, "SELECT * FROM tanaman_sawit");
        } catch (Exception e) {
        }
    }
    
    private void ubahAction() {
        try {
            mycode.ubahtanaman(
                txtIdTanaman.getText(),
                txtIdBlok.getText(),
                txtJenisBibit.getText(),
                txtTahunTanam.getText(),
                txtKeterangan.getText()
            );
            mycode.tampilDatatanaman(tabelTanaman, "SELECT * FROM tanaman_sawit");
        } catch (Exception e) {
        }
    }
    
    private void hapusAction() {
        try {
            mycode.hapustanaman(txtIdTanaman.getText());
            mycode.tampilDatatanaman(tabelTanaman, "SELECT * FROM tanaman_sawit");
            bersihForm();
        } catch (Exception e) {
        }
    }
    
    private void cariAction() {
        String c = txtCari.getText();
        String cari = "SELECT * FROM tanaman_sawit WHERE "
                + "id_tanaman LIKE '%"+c+"%'"
                + " OR id_blok LIKE '%"+c+"%'"
                + " OR jenis_bibit LIKE '%"+c+"%'";
        mycode.tampilDatatanaman(tabelTanaman, cari);
    }
    
    private void tabelKlikAction() {
        int baris = tabelTanaman.getSelectedRow();
        if (baris != -1) {
            txtIdTanaman.setText(tabelTanaman.getValueAt(baris, 0).toString());
            txtIdBlok.setText(tabelTanaman.getValueAt(baris, 1).toString());
            txtJenisBibit.setText(tabelTanaman.getValueAt(baris, 2).toString());
            txtTahunTanam.setText(tabelTanaman.getValueAt(baris, 3).toString());
            txtKeterangan.setText(tabelTanaman.getValueAt(baris, 4).toString());
        }
    }
    
    private void bersihForm() {
        txtIdTanaman.setText("");
        txtIdBlok.setText("");
        txtJenisBibit.setText("");
        txtTahunTanam.setText("");
        txtKeterangan.setText("");
    }
}
