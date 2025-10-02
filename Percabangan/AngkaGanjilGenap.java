package Percabangan;
//Menyatakan bahwa file ini adalah bagian dari package bernama Percabangan.
import java.util.Scanner;
//Mengimpor class Scanner dari Java util Scanner digunakan untuk membaca input dari pengguna 
public class AngkaGanjilGenap {
    //
    public static void main(String[] args) {
        //public adalah akses modifier yang memungkinkan metode ini diakses dari luar 
        //main adalah metode utama yang akan dieksekusi saat program dijalankan 
        //args adalah metode utama yang akan digunakan untuk menerima argumen 
        //dari commad line 
    Scanner input = new Scanner(System.in);
//digunakan untukmenerima input dari pengguna lewat keyboard
    System.out.print("Inputkan Angka Pertama: ");
//menamplkan teks ke layar untuk meminta pengguna memasukkan angka pertama
    int angka1 = input.nextInt();
//membaca input bilangan bulat dan menyimpan ke variabel angka1
    System.out.println("Inputkan Angka Kedua: ");
    //system.out.println adalah perintah untuk mencetak teks ke laya 
        //"Hello World!" adalah teks yang di cetak
    int angka2 = input.nextInt();
//meminta pengguna memasukkan angka kedua, lalu menyimpan ke vairabel angka2
    if (angka1 % 2 == 0) {
        System.out.println("Angka pertama: " + angka1 + " adalah BILANGAN GENAP");
    } else { 
        System.out.println("Angka pertama: " + angka1 + " adalah BILANGAN GANJIL");
    }
//mengecek apakah angka oertama genap atau ganjil
    if (angka2 % 2 == 0) {
        System.out.println("Angka kedua; " + angka2 + " adalah BILANGAN GENAP");
    } else {
        System.out.println("Angka kedua: " + angka2 + " adalah BILANGAN GANJIL");
        ////mengecek apakah angka oertama genap atau ganjil
    }
}
}