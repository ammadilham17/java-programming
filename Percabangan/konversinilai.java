package Percabangan;
//Menyatakan bahwa file ini adalah bagian dari package bernama Percabangan.
import java.util.Scanner;
//Mengimpor class Scanner dari Java util Scanner digunakan untuk membaca input dari pengguna 
public class konversinilai {///Mendefinisikan sebuah class dengan nama konversinilai. Semua kode berada di dalam class ini.
    public static void main(String[] args) {////itik masuk utama program Java. Program akan mulai dijalankan dari sini.
        Scanner input = new Scanner(System.in);
//Membuat objek input dari class Scanner untuk membaca input dari keyboard.
        System.out.print("Inputkan score angka: ");///menamplkan teks ke layar untuk meminta pengguna memasukkan score angka
        int score = input.nextInt();//Membaca nilai angka (score) dari input pengguna, disimpan dalam variabel score.
        String nilaihuruf;
//Mendeklarasikan variabel nilaihuruf untuk menyimpan nilai dalam bentuk huruf ("A", "B", dst).
        if (score >= 80 && score <= 100) {
            nilaihuruf = "A";//Jika nilai antara 80–100, maka nilaihuruf = "A".
        } else if (score >= 71 && score <= 80) {
            nilaihuruf = "B";//Jika nilai antara 71–80, maka nilaihuruf = "B".
        } else if (score >= 51 && score <= 70) {
            nilaihuruf = "C";//Jika nilai antara 51–70, maka nilaihuruf = "C".
        }  else if (score >= 21 && score <= 50) {
            nilaihuruf =  "D";//Jika nilai antara 21–50, maka nilaihuruf = "D".
        } else {
            nilaihuruf = "E";//Jika nilai kurang dari 21 atau lebih dari 100, maka nilaihuruf = "E".
        }

        System.out.println("Nilainya adalah " + nilaihuruf);
    }//Menampilkan hasil konversi nilai huruf ke layar.
}