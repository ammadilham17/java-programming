package Percabangan;
//Menyatakan bahwa file ini adalah bagian dari package bernama Percabangan.
import javax.swing.JOptionPane;
//Mengimpor class JOptionPane dari library Swing untuk membuat dialog input/output grafis (GUI).
public class KonversiPlatKendaraan {
    public static void main(String[] args) {
        String platnomor = JOptionPane.showInputDialog("Inputkan kode plat nomor");
//Menampilkan kotak input GUI untuk meminta pengguna memasukkan kode plat nomor (misalnya "L", "N", atau "P").
        switch (platnomor) {//Mengecek isi dari platnomor menggunakan struktur switch-case.
            case "P"://Jika input adalah "P", tampilkan daerah yang menggunakan plat "P".
            System.out.println("Jember, Banyuwangi, Bondowoso, Situbondo");
            break;
            case "N"://Jika input adalah "N", tampilkan daerah yang menggunakan plat "N".
            System.out.println("Lumajang, Probolinggo, Pasuruan, Malang");
            break;
            case "L"://Jika input adalah "L", tampilkan daerah yang menggunakan plat "L".
            System.out.println("Surabaya");
            break;
            default:
            System.out.println("Yang Anda inputkan tidak tersedia dalam data kami");
        }//Jika input bukan "P", "N", atau "L", maka tampilkan pesan bahwa data tidak tersedia.
    }
}