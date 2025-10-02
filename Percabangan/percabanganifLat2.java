package Percabangan;
//Menyatakan bahwa file ini adalah bagian dari package bernama Percabangan.
import java.util.Scanner;
//Mengimpor class Scanner dari Java util Scanner digunakan untuk membaca input dari pengguna 
public class percabanganifLat2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //Membuat objek input untuk membaca input dari pengguna.
        int belanja;
//Mendeklarasikan variabel belanja untuk menyimpan total belanja pengguna.
        System.out.print("Inputkan total belanja Anda: ");
        //Menampilkan pesan agar pengguna memasukkan total belanja.
        belanja = input.nextInt();
//Membaca nilai total belanja yang dimasukkan pengguna dan menyimpannya di variabel belanja.
        if (belanja >= 500000) {
            System.out.println("Selamat Anda mendapatkan hadiah gantungan kunci");
            //Jika total belanja lebih besar atau sama dengan 500.000, tampilkan pesan hadiah.
        } else {
            int selisihbelanja = 500000 - belanja;
            System.out.println("Belanja Anda kurang dari Rp. 500.000");
            System.out.println("Silahkan tambah lagi belanjanya senilai Rp. "+ selisihbelanja);
            System.out.println("Agar mendapatkan bonus gantungan kunci");
            //Jika total belanja kurang dari 500.000, hitung selisih yang harus dibayar lagi dan beri tahu pengguna agar menambah belanja.
        }
    }
}