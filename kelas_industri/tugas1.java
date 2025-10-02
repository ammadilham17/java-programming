package kelas_industri;

import javax.swing.JOptionPane;

public class tugas1 {
    public static void main(String[] args) {
        int panjang = Integer.parseInt(JOptionPane.showInputDialog("Inputkan Panjang: "));
        int lebar = Integer.parseInt(JOptionPane.showInputDialog("Inputkan Lebar: "));
        
        int hasil = panjang * lebar;

        System.out.println("Luas Persegi Panjang = " + hasil);
    }
}
