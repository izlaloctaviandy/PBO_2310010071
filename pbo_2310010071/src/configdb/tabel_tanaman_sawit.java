package configdb;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.sql.ResultSetMetaData;

public class tabel_tanaman_sawit {

    private Connection Koneksidb;
    private String username = "root";
    private String password = "";
    private String dbname   = "pbo_2310010071";
    private String urlKoneksi = "jdbc:mysql://localhost/" + dbname;

    public boolean duplikasi = false;

    public tabel_tanaman_sawit(){
        try {
            Driver dbdriver = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(dbdriver);
            Koneksidb = DriverManager.getConnection(urlKoneksi, username, password);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
        }
    }

    public void simpantanaman02(String idTanaman, String idBlok, String jenisBibit,
                                String tahunTanam, String ket){
        try {
            String sqlsimpan = "insert into tanaman_sawit(id_tanaman, id_blok, jenis_bibit, tahun_tanam, keterangan)"
                    + " value (?, ?, ?, ?, ?)";
            String sqlcari = "select * from tanaman_sawit where id_tanaman=?";

            PreparedStatement cari = Koneksidb.prepareStatement(sqlcari);
            cari.setString(1, idTanaman);
            ResultSet data = cari.executeQuery();
            if (data.next()){
                JOptionPane.showMessageDialog(null, "ID tanaman sudah terdaftar");
                this.duplikasi = true;
            } else {
                this.duplikasi = false;
                PreparedStatement perintah = Koneksidb.prepareStatement(sqlsimpan);
                perintah.setString(1, idTanaman);
                perintah.setString(2, idBlok);
                perintah.setString(3, jenisBibit);
                perintah.setString(4, tahunTanam);
                perintah.setString(5, ket);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "Data berhasil disimpan");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahtanaman(String idTanaman, String idBlok, String jenisBibit,
                            String tahunTanam, String ket){
        try {
            String sqlubah = "update tanaman_sawit set id_blok=?, jenis_bibit=?, tahun_tanam=?, keterangan=?"
                    + " where id_tanaman=?";
            PreparedStatement perintah = Koneksidb.prepareStatement(sqlubah);
            perintah.setString(1, idBlok);
            perintah.setString(2, jenisBibit);
            perintah.setString(3, tahunTanam);
            perintah.setString(4, ket);
            perintah.setString(5, idTanaman);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapustanaman(String idTanaman){
        try {
            String sqlhapus = "delete from tanaman_sawit where id_tanaman=?";
            PreparedStatement perintah = Koneksidb.prepareStatement(sqlhapus);
            perintah.setString(1, idTanaman);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void tampilDatatanaman(JTable komponentabel, String SQL){
        try {
            PreparedStatement perintah = Koneksidb.prepareStatement(SQL);
            ResultSet data = perintah.executeQuery();
            ResultSetMetaData meta = data.getMetaData();
            int jumlahkolom = meta.getColumnCount();
            DefaultTableModel modeltabel = new DefaultTableModel();

            modeltabel.addColumn("id_tanaman");
            modeltabel.addColumn("id_blok");
            modeltabel.addColumn("jenis_bibit");
            modeltabel.addColumn("tahun_tanam");
            modeltabel.addColumn("keterangan");

            while (data.next()){
                Object[] row = new Object[jumlahkolom];
                for (int i = 1; i <= jumlahkolom; i++){
                    row[i-1] = data.getObject(i);
                }
                modeltabel.addRow(row);
            }
            komponentabel.setModel(modeltabel);
        } catch (Exception e) {
        }
    }
}
