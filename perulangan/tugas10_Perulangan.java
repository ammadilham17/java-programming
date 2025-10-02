
import java.util.Scanner;


public class tugas10_Perulangan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String jawabanUser = "";
        while (!jawabanUser.equalsIgnoreCase("ya")) {
            System.out.println("Apakah anda yakin ingin keluar? Jawab (ya/tidak): ");
            jawabanUser = input.nextLine();
    }
}
}