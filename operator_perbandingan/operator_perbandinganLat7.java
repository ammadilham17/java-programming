package operator_perbandingan;

public class operator_perbandinganLat7 {
    public static void main(String[] args) {
        boolean hasilperbandingan;
        int a = 10;
        int b = 15;

        System.out.println("Nilai a = " + a + "\nilai b = " + b + "\n");
        
        // membandingkan apakah a sama dengan b?
        hasilperbandingan = a == b;
        System.out.println("a == b ? " + hasilperbandingan);

        // membandingkan apakah a tidak sama dengan b?
        hasilperbandingan = a != b;
        System.out.println("a != b ? " + hasilperbandingan);

        // membandingkan apakah a lebih besar dari b?
        hasilperbandingan = a > b;
        System.out.println("a > b ? " + hasilperbandingan);

        // membandingkan apakah a lebih kecil dari b ?
        hasilperbandingan = a < b;
        System.out.println("a < b ? " + hasilperbandingan);

        // membandingkan apakah a lebih besar sama b ?
        hasilperbandingan = a > b;
        System.out.println("a >= b ? " + hasilperbandingan);

        // hasil perbandingkan apakah a lebih kecil sama b ?
        hasilperbandingan = a <= b;
        System.out.println("a <= b ? " + hasilperbandingan);
    }
}
