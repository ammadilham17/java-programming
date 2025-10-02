package Percabangan;
//Menyatakan bahwa file ini adalah bagian dari package bernama Percabangan.
import java.util.Scanner;
//Mengimpor class Scanner dari Java util Scanner digunakan untuk membaca input dari pengguna 
public class percabanganifLat1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //Membuat objek input untuk membaca input dari pengguna.
        int belanja;
//Mendeklarasikan variabel belanja untuk menyimpan total belanja pengguna.

        System.out.print("Inputkan total belanja anda: ");
        //Menampilkan pesan agar pengguna memasukkan total belanja.
        belanja = input.nextInt();
        //Membaca nilai total belanja yang dimasukkan pengguna dan menyimpannya di variabel belanja.
        if (belanja >= 500000) {
            System.out.println("Selamat Anda mendapatkan hadiah gantungan kunci");
            //Mengecek apakah belanja lebih besar atau sama dengan 500000.
//Jika iya, program menampilkan pesan bahwa pengguna mendapatkan hadiah gantungan kunci.
        }
    }
}
