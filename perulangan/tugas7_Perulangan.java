
import java.util.Scanner;

public class tugas7_Perulangan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int penambahan = 2;
        int nilai = 3;

        System.out.println("Inputkan jumlah daret: ");
        int jumlahdaret = input.nextInt();

        for (int i = 1; i <= jumlahdaret; i++) {
            System.out.print(nilai + "\t");
    }
}
}