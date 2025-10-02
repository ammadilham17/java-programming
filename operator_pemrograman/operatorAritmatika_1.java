package operator_pemrograman;
//Package operator_pemrograman merupakan deklarasi nama paket 
//Atau folder lokasi penyimpan file javanya
import java.util.Scanner;
//Mengimpor kelas Scanner dari pustaka Java, yang digunakan untuk mengambil input dari pengguna
public class operatorAritmatika_1 {
    //Mendeklarasikan kelas publik bernama operatorAritmatika_1. Ini
    // adalah nama file Java yang harus sama dengan nama kelas jika public.
    public static void main(String[] args) {
        //Merupakan titik awal eksekusi program Java. Semua program Java akan mulai dieksekusi dari fungsi
        Scanner input = new Scanner(System.in);
//Membuat objek Scanner dengan nama input untuk membaca data dari keyboard (System.in).
        System.out.print("Inputkan alas: ");
        //digunakan untuk menampilkan teks ke layar.
        int alas = input.nextInt();

        System.out.print("Inputkan tinggi: ");
        int tinggi = input.nextInt();
//mengambil input integer dari pengguna dan menyimpannya ke variabel alas dan tinggi.
        double luasSegitiga = 0.5 * (alas * tinggi);
        //mengambil input integer dari pengguna dan menyimpannya ke variabel alas dan tinggi.
        //Hasilnya disimpan di variabel luasSegitiga bertipe double.
        System.out.println("\nMaka Luas Segitiga = " + luasSegitiga);
        //Menampilkan hasil perhitungan luas segitiga ke layar.
    }
}
