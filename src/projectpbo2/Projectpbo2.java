package projectpbo2;

// Meng-import class configdb dari package CRUD
//import CRUD.configdb;
//import java.sql.Connection;
import frame.frameUtama;

public class Projectpbo2 {

    public static void main(String[] args) {
        //new configdb().simpandvd("d001", "Kisah Warganet", "Drama", "70", "2026");
        //System.out.println("Menjalankan program utama...");

        //Memanggil method getKoneksi() dari class configdb
        //Connection conn = configdb.getKoneksi();

        //if (conn != null) {
          //  System.out.println("Status: Siap melakukan operasi database.");
        //} else {
      //      System.out.println("Status: Gagal terhubung ke database. Periksa MySQL/Laragon.");
        //}
         new frameUtama().setVisible(true);
    }
}