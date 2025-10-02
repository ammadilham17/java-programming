package kelas_industri;
import java.util.Scanner;
public class tugas3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Tes Tama-Tama ===");

        System.out.print("Masukkan nilai tes pushup (0-100): ");
        int tesPushUp = input.nextInt();

        System.out.print("Masukkan nilai akademik (0-100): ");
        int akademik = input.nextInt();

        System.out.print("Masukkan nilai psikotes (0-100): ");
        int psikotes = input.nextInt();

        System.out.print("Masukkan nilai tes kesehatan (0-100): ");
        int kesehatan = input.nextInt();

        String hasil = (tesPushUp >= 70 && akademik >= 70 && psikotes >= 65 && kesehatan >= 60)
                ? "SELAMAT! Anda LOLOS Tes Tama-Tama."
                : "Maaf, Anda TIDAK LOLOS Tes Tama-Tama.";

        System.out.println("\nHasil Seleksi: " + hasil);
    }
}
