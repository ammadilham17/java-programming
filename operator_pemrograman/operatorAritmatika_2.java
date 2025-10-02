package operator_pemrograman;
//Package operator_pemrograman merupakan deklarasi nama paket 
//Atau folder lokasi penyimpan file javanya
import  java.io.*;
//Mengimpor semua kelas dari paket java.io yang digunakan untuk input/output, seperti BufferedReader
public class operatorAritmatika_2 {
    //Mendeklarasikan kelas publik bernama operatorAritmatika_2
   public static void main(String[] args) throws IOException {
    //Metode main sebagai titik awal eksekusi program

//throws IOException dibutuhkan karena BufferedReader 
//bisa melemparkan exception jika terjadi error saat membaca input
       BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
//Membuat objek BufferedReader untuk membaca input dari pengguna melalui console (System.in)
       System.out.print("Inputkan nilai a: ");
       int a = Integer.parseInt(input.readLine());
////Menampilkan pesan untuk meminta pengguna menginput nilai a
       System.out.print("Inputkan b: ");
       int b = Integer.parseInt(input.readLine());
//sama seperti sebelumnya, meminta dan membaca nilai b dari pengguna
       System.out.print("Inputkan c: ");
       int c = Integer.parseInt(input.readLine());
//Membaca input nilai c dari pengguna.
       int hasil = a + b * c;
       //Melakukan operasi aritmatika: b * c dihitung lebih dulu
       // (karena prioritas operator * lebih tinggi), lalu hasilnya dijumlahkan dengan a
//Hasil disimpan dalam variabel hasil
       System.out.println("\nMaka Hasil Perhitungan = " + hasil);
      //Menampilkan hasil perhitungan ke layar dengan teks tambahan
   } 
}
