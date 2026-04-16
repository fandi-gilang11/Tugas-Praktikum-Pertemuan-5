import java.util.Set;
import java.util.TreeSet;

public class Latihan2 {
    public static void main(String[] args) {
        Set<String> daftarBuku = new TreeSet<>();
        
        daftarBuku.add("Dilan 1990");
        daftarBuku.add("Laskar Pelangi");
        daftarBuku.add("Mahaguru");
        daftarBuku.add("Mengejar Matahari");
        daftarBuku.add("Dilan 1991");
        daftarBuku.add("Milea");
        daftarBuku.add("Perahu Kertas");

        // ngecek buku "Mahaguru" ada di daftar atau nggak
        if (daftarBuku.contains("Mahaguru")) {
            System.out.println("Buku Mahaguru ada\n");
            // kalau ada, bukunya dihapus dari daftar karena ceritanya lagi dipinjam
            daftarBuku.remove("Mahaguru");
        } else {
            System.out.println("Buku Mahaguru tidak ditemukan\n");
        }

        System.out.println("Daftar Buku setelah Mahaguru dipinjam:");
        
        // nampilin sisa buku pakai for-loop biasa tanpa index (for-each)
        int nomor = 1;
        for (String buku : daftarBuku) {
            System.out.println(nomor + ". " + buku);
            nomor++;
        }
    }
}