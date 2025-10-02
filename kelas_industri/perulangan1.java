package kelas_industri;

public class perulangan1 {
    public static void main(String[] args) {
        int i = 1;
        int angka = 1;

        while (i <= 10) {
            if (angka % 3 == 0) {
                System.out.println(angka);
            } else {
                angka++; // jika tidak habis dibagi 3
            }
            i++;
            angka++;
        }
    }
}

