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

public class tabel_blok {

    private Connection Koneksidb;
    private String username = "root";
    private String password = "";
    private String dbname   = "pbo_2310010071";
    private String urlKoneksi = "jdbc:mysql://localhost/" + dbname;

    public boolean duplikasi = false;

    public tabel_blok(){
        try {
            Driver dbdriver = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(dbdriver);
            Koneksidb = DriverManager.getConnection(urlKoneksi, username, password);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
        }
    }

    public void simpanblok02(String idBlok, String idPerkebunan, String kode, String luas,
                             String jumlahPohon, String usia){
        try {
            String sqlsimpan = "insert into blok(id_blok, id_perkebunan, kode_blok, luas_ha, jumlah_pohon, usia_rata_rata_tahun)"
                    + " value (?, ?, ?, ?, ?, ?)";
            String sqlcari = "select * from blok where id_blok=?";

            PreparedStatement cari = Koneksidb.prepareStatement(sqlcari);
            cari.setString(1, idBlok);
            ResultSet data = cari.executeQuery();
            if (data.next()){
                JOptionPane.showMessageDialog(null, "ID blok sudah terdaftar");
                this.duplikasi = true;
            } else {
                this.duplikasi = false;
                PreparedStatement perintah = Koneksidb.prepareStatement(sqlsimpan);
                perintah.setString(1, idBlok);
                perintah.setString(2, idPerkebunan);
                perintah.setString(3, kode);
                perintah.setString(4, luas);
                perintah.setString(5, jumlahPohon);
                perintah.setString(6, usia);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "Data berhasil disimpan");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahblok(String idBlok, String idPerkebunan, String kode, String luas,
                         String jumlahPohon, String usia){
        try {
            String sqlubah = "update blok set id_perkebunan=?, kode_blok=?, luas_ha=?, jumlah_pohon=?, usia_rata_rata_tahun=?"
                    + " where id_blok=?";
            PreparedStatement perintah = Koneksidb.prepareStatement(sqlubah);
            perintah.setString(1, idPerkebunan);
            perintah.setString(2, kode);
            perintah.setString(3, luas);
            perintah.setString(4, jumlahPohon);
            perintah.setString(5, usia);
            perintah.setString(6, idBlok);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusblok(String idBlok){
        try {
            String sqlhapus = "delete from blok where id_blok=?";
            PreparedStatement perintah = Koneksidb.prepareStatement(sqlhapus);
            perintah.setString(1, idBlok);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void tampilDatablok(JTable komponentabel, String SQL){
        try {
            PreparedStatement perintah = Koneksidb.prepareStatement(SQL);
            ResultSet data = perintah.executeQuery();
            ResultSetMetaData meta = data.getMetaData();
            int jumlahkolom = meta.getColumnCount();
            DefaultTableModel modeltabel = new DefaultTableModel();

            modeltabel.addColumn("id_blok");
            modeltabel.addColumn("id_perkebunan");
            modeltabel.addColumn("kode_blok");
            modeltabel.addColumn("luas_ha");
            modeltabel.addColumn("jumlah_pohon");
            modeltabel.addColumn("usia_rata_rata_tahun");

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
