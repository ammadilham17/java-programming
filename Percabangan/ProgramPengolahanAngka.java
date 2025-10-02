package Percabangan;
//Menyatakan bahwa file ini adalah bagian dari package bernama Percabangan.
import java.util.Scanner;
//Mengimpor class Scanner dari Java util Scanner digunakan untuk membaca input dari pengguna 
public class ProgramPengolahanAngka {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int angka1 = 0, angka2 = 0;
//Membuat objek input untuk membaca input dari pengguna.
// Mendeklarasikan dua variabel angka1 dan angka2 untuk menyimpan angka yang dimasukkan.
        System.out.println("Pilihan menu:");
        System.out.println("1. Penentuan Angka Terbesar");
        System.out.println("2. Penentuan Angka Ganjil dan Genap");
        System.out.print("Masukkan pilihan Anda: ");
        int pilihanmenu = input.nextInt();
//Menampilkan menu pilihan ke pengguna dan membaca pilihan yang dimasukkan.
        switch (pilihanmenu) {
            //Mulai percabangan berdasarkan nilai pilihanmenu.
            case 1:
                System.out.print("Inputkan Angka Pertama: ");
                angka1 = input.nextInt();

                System.out.print("Inputkan Angka Kedua: ");
                angka2 = input.nextInt();

                if (angka1 > angka2) {
                    System.out.println("Angka pertama: " + angka1 + " lebih besar dari angka kedua: " + angka2);
                } else {
                    System.out.println("Angka kedua: " + angka2 + " lebih besar dari angka pertama: " + angka1);
                }
                break;
//Meminta input dua angka, kemudian menentukan dan menampilkan angka mana yang lebih besar.
            case 2:
                System.out.print("Inputkan Angka Pertama: ");
                angka1 = input.nextInt();

                System.out.print("Inputkan Angka Kedua: ");
                angka2 = input.nextInt();

                if (angka1 % 2 == 0) {
                    System.out.println("Angka pertama: " + angka1 + " adalah BILANGAN GENAP");
                } else {
                    System.out.println("Angka pertama: " + angka1 + " adalah BILANGAN GANJIL");
                }

                if (angka2 % 2 == 0) {
                    System.out.println("Angka kedua: " + angka2 + " adalah BILANGAN GENAP");
                } else {
                    System.out.println("Angka kedua: " + angka2 + " adalah BILANGAN GANJIL");
                }
                break;
//Meminta input dua angka, kemudian menentukan apakah masing-masing angka tersebut ganjil atau genap dan menampilkan hasilnya.
            default:
                System.out.println("Pilihan anda tidak tersedia");
                //Jika pengguna memasukkan pilihan selain 1 atau 2, program akan menampilkan pesan bahwa pilihan tidak tersedia
            }
        }
    }