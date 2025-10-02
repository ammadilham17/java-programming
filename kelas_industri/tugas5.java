package kelas_industri;

import java.util.Scanner;

public class tugas5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("PT Indofood.");
        System.out.println("===============");
        System.out.print("Apakah anda bersedia bekerja di PT.Indofood? : ");
        String a = input.nextLine();
        System.out.print("Apakah anda bersedia bekerja sebagai sebagai Manager? : ");
        String b = input.next();

        String hasil;
    

        if (a != "ya" && b != "ya") {
            System.out.println("Selamat anda diterima diperusahaan PT.Indofood.");
        } else {
            System.out.println("Maaf anda belum diterima.");
        }
    }    
}
