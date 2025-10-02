package operator_bitwise;

public class operator_bitwise {
    public static void main(String[] args) {
        // penulisan tipe data dan variabel
        int a = 10;
        int b = 12;
        int hasil;

        // operator bitwise
        hasil = a & b; // hasil =8
        System.out.println("Hasil dari a & b = " + hasil);
        
        hasil = a ^ b;
        System.out.println("Hasil dari a ^ b : " + hasil);

        hasil = ~a;
        System.out.println("Hasil dari ~a : " + hasil);

        hasil = a << 1;
        System.out.println("Hasil dari a << 1 : " + hasil);

        hasil = b >> 1;
        System.out.println("Hasil dari b >> 1 : " + hasil);
    }
}
