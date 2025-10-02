package Percabangan;
//Menyatakan bahwa file ini adalah bagian dari package bernama Percabangan.
import java.io.*;
//Mengimpor seluruh kelas di paket java.io
public class penentuhargacelana {
    public static void main(String[] args) throws IOException {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
//Membuat objek input untuk membaca input dari keyboard menggunakan BufferedReader.
        System.out.print("Merknya apa: ");
        String merk = input.readLine();
//Menampilkan pesan dan membaca input merk celana dari pengguna.
        int ukuran = 0;
        int harga = 0;
//Mendeklarasikan variabel ukuran dan harga dengan nilai awal 0.
        if (merk.equals("ABC")) {
            System.out.print("Ukurannya apa: ");
            ukuran = Integer.parseInt(input.readLine());

            if (ukuran >= 26 && ukuran <= 30) {
                harga = 160000;
            } else if (ukuran >= 31 && ukuran <= 34) {
                harga = 180000;
            }

            System.out.println("Merk: " + merk);
            System.out.println("Ukuran: " + ukuran);
            System.out.println("Harga: Rp. " + harga);
            ////Jika merk yang diinput adalah "ABC",

//program meminta input ukuran celana,
//menentukan harga berdasarkan ukuran,
//dan menampilkan merk, ukuran, dan harga.
        } else if (merk.equals("DEF")) {
            System.out.print("Ukurannya apa: ");
            ukuran = Integer.parseInt(input.readLine());

            if (ukuran >= 26 && ukuran <= 30) {
                harga = 220000;
            } else if (ukuran >= 31 && ukuran <= 34) {
            harga = 220000;
        }

        System.out.println("Merk: " + merk);
        System.out.println("Ukuran: " + ukuran);
        System.out.println("Harga: Rp. " + harga);
        //Jika merk adalah "DEF",
//program meminta input ukuran,
//menentukan harga (dalam kasus ini harga sama untuk semua ukuran antara 26-34),
//lalu menampilkan merk, ukuran, dan harga.
        } else {
            System.out.println("Maaf, tidak ada merk yang anda inputkan");
            //Jika merk selain "ABC" dan "DEF", program menampilkan pesan bahwa merk tidak tersedia.
        }
    }
}
