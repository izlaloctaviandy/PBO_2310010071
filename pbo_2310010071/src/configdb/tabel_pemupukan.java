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

public class tabel_pemupukan {

    private Connection Koneksidb;
    private String username = "root";
    private String password = "";
    private String dbname   = "pbo_2310010071";
    private String urlKoneksi = "jdbc:mysql://localhost/" + dbname;

    public boolean duplikasi = false;

    public tabel_pemupukan(){
        try {
            Driver dbdriver = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(dbdriver);
            Koneksidb = DriverManager.getConnection(urlKoneksi, username, password);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
        }
    }

    public void simpanpemupukan02(String idPem, String idBlok, String tanggal,
                                  String jenisPupuk, String dosis, String ket){
        try {
            String sqlsimpan = "insert into pemupukan(id_pemupukan, id_blok, tanggal_pemupukan, jenis_pupuk, dosis_kg_per_ha, keterangan)"
                    + " value (?, ?, ?, ?, ?, ?)";
            String sqlcari = "select * from pemupukan where id_pemupukan=?";

            PreparedStatement cari = Koneksidb.prepareStatement(sqlcari);
            cari.setString(1, idPem);
            ResultSet data = cari.executeQuery();
            if (data.next()){
                JOptionPane.showMessageDialog(null, "ID pemupukan sudah terdaftar");
                this.duplikasi = true;
            } else {
                this.duplikasi = false;
                PreparedStatement perintah = Koneksidb.prepareStatement(sqlsimpan);
                perintah.setString(1, idPem);
                perintah.setString(2, idBlok);
                perintah.setString(3, tanggal);
                perintah.setString(4, jenisPupuk);
                perintah.setString(5, dosis);
                perintah.setString(6, ket);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "Data berhasil disimpan");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahpemupukan(String idPem, String idBlok, String tanggal,
                              String jenisPupuk, String dosis, String ket){
        try {
            String sqlubah = "update pemupukan set id_blok=?, tanggal_pemupukan=?, jenis_pupuk=?, dosis_kg_per_ha=?, keterangan=?"
                    + " where id_pemupukan=?";
            PreparedStatement perintah = Koneksidb.prepareStatement(sqlubah);
            perintah.setString(1, idBlok);
            perintah.setString(2, tanggal);
            perintah.setString(3, jenisPupuk);
            perintah.setString(4, dosis);
            perintah.setString(5, ket);
            perintah.setString(6, idPem);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapuspemupukan(String idPem){
        try {
            String sqlhapus = "delete from pemupukan where id_pemupukan=?";
            PreparedStatement perintah = Koneksidb.prepareStatement(sqlhapus);
            perintah.setString(1, idPem);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void tampilDatapemupukan(JTable komponentabel, String SQL){
        try {
            PreparedStatement perintah = Koneksidb.prepareStatement(SQL);
            ResultSet data = perintah.executeQuery();
            ResultSetMetaData meta = data.getMetaData();
            int jumlahkolom = meta.getColumnCount();
            DefaultTableModel modeltabel = new DefaultTableModel();

            modeltabel.addColumn("id_pemupukan");
            modeltabel.addColumn("id_blok");
            modeltabel.addColumn("tanggal_pemupukan");
            modeltabel.addColumn("jenis_pupuk");
            modeltabel.addColumn("dosis_kg_per_ha");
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
