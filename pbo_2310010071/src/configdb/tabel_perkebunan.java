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

public class tabel_perkebunan {

    private Connection Koneksidb;
    private String username = "root";
    private String password = "";
    private String dbname   = "pbo_2310010071";
    private String urlKoneksi = "jdbc:mysql://localhost/" + dbname;

    public String CEK_NAMA = null;
    public String CEK_LOKASI = null;
    public String CEK_JENIS_TANAH = null;
    public boolean duplikasi = false;

    public tabel_perkebunan(){
        try {
            Driver dbdriver = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(dbdriver);
            Koneksidb = DriverManager.getConnection(urlKoneksi, username, password);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
        }
    }

    public void simpanperkebunan02(String id, String nama, String lokasi, String luas,
                                   String jenisTanah, String ket){
        try {
            String sqlsimpan = "insert into perkebunan(id_perkebunan, nama_perkebunan, lokasi, luas_ha, jenis_tanah, keterangan)"
                    + " value (?, ?, ?, ?, ?, ?)";
            String sqlcari = "select * from perkebunan where id_perkebunan=?";

            PreparedStatement cari = Koneksidb.prepareStatement(sqlcari);
            cari.setString(1, id);
            ResultSet data = cari.executeQuery();

            if (data.next()){
                JOptionPane.showMessageDialog(null, "ID perkebunan sudah terdaftar");
                this.duplikasi = true;
                this.CEK_NAMA = data.getString("nama_perkebunan");
                this.CEK_LOKASI = data.getString("lokasi");
                this.CEK_JENIS_TANAH = data.getString("jenis_tanah");
            } else {
                this.duplikasi = false;
                this.CEK_NAMA = null;
                this.CEK_LOKASI = null;
                this.CEK_JENIS_TANAH = null;

                PreparedStatement perintah = Koneksidb.prepareStatement(sqlsimpan);
                perintah.setString(1, id);
                perintah.setString(2, nama);
                perintah.setString(3, lokasi);
                perintah.setString(4, luas);
                perintah.setString(5, jenisTanah);
                perintah.setString(6, ket);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "Data berhasil disimpan");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahperkebunan(String id, String nama, String lokasi, String luas,
                               String jenisTanah, String ket){
        try {
            String sqlubah = "update perkebunan set nama_perkebunan=?, lokasi=?, luas_ha=?, jenis_tanah=?, keterangan=?"
                    + " where id_perkebunan=?";
            PreparedStatement perintah = Koneksidb.prepareStatement(sqlubah);
            perintah.setString(1, nama);
            perintah.setString(2, lokasi);
            perintah.setString(3, luas);
            perintah.setString(4, jenisTanah);
            perintah.setString(5, ket);
            perintah.setString(6, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusperkebunan(String id){
        try {
            String sqlhapus = "delete from perkebunan where id_perkebunan=?";
            PreparedStatement perintah = Koneksidb.prepareStatement(sqlhapus);
            perintah.setString(1, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void tampilDataperkebunan(JTable komponentabel, String SQL){
        try {
            PreparedStatement perintah = Koneksidb.prepareStatement(SQL);
            ResultSet data = perintah.executeQuery();
            ResultSetMetaData meta = data.getMetaData();
            int jumlahkolom = meta.getColumnCount();

            DefaultTableModel modeltabel = new DefaultTableModel();
            modeltabel.addColumn("id_perkebunan");
            modeltabel.addColumn("nama_perkebunan");
            modeltabel.addColumn("lokasi");
            modeltabel.addColumn("luas_ha");
            modeltabel.addColumn("jenis_tanah");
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
