package Percabangan;
//Menentukan bahwa file ini berada di dalam package bernama Percabangan.
import java.util.Scanner;
//Mengimpor class Scanner dari Java util Scanner digunakan untuk membaca input dari pengguna 
public class Angkatrebesar {
    //Mendefinisikan sebuah class dengan nama Angkatrebesar. Semua kode berada di dalam class ini.
   public static void main(String[] args) {
    //itik masuk utama program Java. Program akan mulai dijalankan dari sini.
    Scanner input = new Scanner(System.in);
//Membuat objek input dari class Scanner untuk membaca input dari keyboard.
    System.out.print("Inputkan Angka Pertama: ");
    //Menampilkan teks ke layar agar pengguna menginput angka pertama (tanpa ganti baris).
    int angka1 = input.nextInt();
//Membaca angka bulat pertama yang diketik oleh pengguna dan menyimpannya ke variabel angka1.
    System.out.println("Inputkan Angka Kedua: ");
    //Menampilkan teks ke layar agar pengguna menginput angka kedua (tanpa ganti baris).
    int angka2 = input.nextInt();
    //Membaca angka bulat kedua dari input pengguna dan menyimpannya ke variabel angka2.
    if (angka1 > angka2) {
        //Mengecek apakah angka1 lebih besar dari angka2.
        System.out.println("Angka p+-----ertama: " + angka1 + " lebih besar dari angka kedua: " + angka2);
        //Menampilkan hasil jika angka pertama lebih besar.
    } else {
      //  Mengecek apakah angka2 lebih besar dari angka1.
        System.out.println("Angka kedua: " + angka2 + " lebih besar dari angka pertama " + angka1);
        //Menampilkan pesan bahwa kedua angka sama.
   } 
}
}