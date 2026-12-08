package CRUD;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class configdb {
    
    // 1. Deklarasikan variabel koneksi di level class agar bisa diakses oleh this.koneksi
    private static Connection koneksi;
    
    // Method dibuat static agar bisa dipanggil langsung tanpa menginstansiasi objek
    public static Connection getKoneksi() {
        try {
            // Driver JDBC MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Konfigurasi URL database praktekpbo2 di Laragon/XAMPP
            String url = "jdbc:mysql://localhost:3306/praktekpbo2"; // Sesuaikan port jika menggunakan 3306
            String user = "root";
            String password = ""; // Default Laragon/XAMPP biasanya kosong
            
            koneksi = DriverManager.getConnection(url, user, password);
            System.out.println("Koneksi ke database praktekpbo2 BERHASIL!");
        } catch (ClassNotFoundException e) {
            System.err.println("Driver JDBC tidak ditemukan: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("Koneksi GAGAL: " + e.getMessage());
        }
        return koneksi;
    }

    public void simpandvd(String kd, String jd, String gr, String qty, String tahun){
        try {
            // 2. Pastikan koneksi sudah aktif sebelum menjalankan query
            if (koneksi == null || koneksi.isClosed()) {
                getKoneksi();
            }
            
            String sqlsimpan = "insert into dvd (KodeDVD, Judul, genre, stok, tahun) values(?,?,?,?,?)";
            PreparedStatement perintah = koneksi.prepareStatement(sqlsimpan);
            perintah.setString(1, kd);
            perintah.setString(2, jd);
            perintah.setString(3, gr);
            perintah.setString(4, qty);
            perintah.setString(5, tahun);
            perintah.executeUpdate();
            System.out.println("Data DVD berhasil disimpan!");
        } catch (SQLException e) {
            // 3. Tampilkan pesan error jika gagal simpan
            System.err.println("Gagal simpan DVD: " + e.getMessage());
        }
    }

    public void ubahdvd(String kd, String jd, String gr, String qty, String tahun){
        try {
            if (koneksi == null || koneksi.isClosed()) {
                getKoneksi();
            }
            
            String sqlubah = "update dvd set Judul = ?, genre = ?, stok = ?, tahun = ? where KodeDVD = ?";
            PreparedStatement perintah = koneksi.prepareStatement(sqlubah);
            perintah.setString(5, kd);
            perintah.setString(1, jd);
            perintah.setString(2, gr);
            perintah.setString(3, qty);
            perintah.setString(4, tahun);
            perintah.executeUpdate();
            System.out.println("Data DVD berhasil diubah!");
        } catch (SQLException e) {
            // Tampilkan pesan error jika gagal ubah
            System.err.println("Gagal ubah DVD: " + e.getMessage());
        }
    }
    
    public void hapusdvd(String kd){
        try {
            if (koneksi == null || koneksi.isClosed()) {
                getKoneksi();
            }
            
            String sqlubah = "Delete from dvd where KodeDVD = ?";
            PreparedStatement perintah = koneksi.prepareStatement(sqlubah);
            perintah.setString(1, kd);
            perintah.executeUpdate();
            System.out.println("Data DVD berhasil dihapus!");
        } catch (SQLException e) {
            // Tampilkan pesan error jika gagal ubah
            System.err.println("Gagal ubah DVD: " + e.getMessage());
        }
    }
}