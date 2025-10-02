package kelas_industri;
import javax.swing.JOptionPane;
public class tugas6 {
    public static void main(String[] args) {
        String platnomor = JOptionPane.showInputDialog("Inputkan kode plat nomor");
        switch (platnomor) {
            case "W":
            System.out.println("Kabupaten Gresik, Kabupaten Sidoarjo, Kabupaten Mojokerto, dan Kabupaten Jombang.");
            break;
            case "A":
            System.out.println("Cilegon, Pandeglang, Lebak, dan Tangerang");
            break;
            case "L":
            System.out.println("Surabaya");
            break;
            default:
            System.out.println("Yang Anda inputkan tidak tersedia dalam data kami");
        }
    }
}

    

