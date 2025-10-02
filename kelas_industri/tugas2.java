package kelas_industri;

import javax.swing.JOptionPane;

public class tugas2 {
    public static void main(String[] args) {
        String nilairapot = JOptionPane.showInputDialog("Inputkan Nilai Rapot: ");
        int nilai = Integer.parseInt(nilairapot);

        String umursiswa = JOptionPane.showInputDialog("Inputkan Umur");
        int umur = Integer.parseInt(umursiswa);
        
        boolean lulus = (nilai >= 78) && (umur >= 15);

        JOptionPane.showMessageDialog(null, "Hasil Seleksi: " + lulus);
    }
}
