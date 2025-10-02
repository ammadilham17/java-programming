package Percabangan;
//Menyatakan bahwa file ini adalah bagian dari package bernama Percabangan.
import java.util.Scanner;
//Mengimpor class Scanner dari Java util Scanner digunakan untuk membaca input dari pengguna 
public class KonversiBulanKe {
    //Mendefinisikan class bernama KonversiBulanKe.
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
//Membuat objek input untuk membaca input dari pengguna melalui keyboard.
        System.out.print("Inputkan angka hari");
        //Menampilkan pesan agar pengguna memasukkan angka hari (tanpa ganti baris).
        int angkahari = input.nextInt();
       //Membaca input angka dari pengguna dan menyimpannya ke variabel angkahari.
        switch (angkahari) {
            case 1:
            System.out.println("Hari Minggu");//Jika angkahari bernilai 1, tampilkan "Hari Minggu", lalu keluar dari switch.
            break;
            case 2:
            System.out.println("Hari Senin"); //Jika angkahari bernilai 2, tampilkan "Hari Senin".
            break;
            case 3:
            System.out.println("Hari Selasa");////Jika angkahari bernilai 3, tampilkan "Hari selasa".
            break;
            case 4:
            System.out.println("Hari Rabu");//Jika angkahari bernilai 4, tampilkan "Hari rabu".
            break;
            case 5:
            System.out.println("Hari Kamis");//Jika angkahari bernilai 5, tampilkan "Hari kamis".
            break;
            case 6:
            System.out.println("Hari Jum\'at");//Jika angkahari bernilai 6, tampilkan "Hari jum'at".
            break;
            case 7:
            System.out.println("Hari Sabtu");//Jika angkahari bernilai 7, tampilkan "Hari sabtu".
            break;
            default://ika angka tidak berada antara 1–7, tampilkan pesan bahwa input tidak valid.
            System.out.println("Angka yang anda input tidak ada");
        }
    }
}
