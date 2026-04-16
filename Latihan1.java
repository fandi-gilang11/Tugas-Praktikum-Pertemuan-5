import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class Latihan1 {
    public static void main(String[] args) {
        // pakai TreeSet biar otomatis urut abjad dan yang dobel langsung hilang
        Set<String> daftarBuku = new TreeSet<>();
        
        // masukin judul-judul bukunya ke dalam set
        daftarBuku.add("Dilan 1990");
        daftarBuku.add("Laskar Pelangi");
        daftarBuku.add("Mahaguru");
        daftarBuku.add("Mengejar Matahari");
        daftarBuku.add("Dilan 1991");
        daftarBuku.add("Milea");
        daftarBuku.add("Perahu Kertas");
        daftarBuku.add("Laskar Pelangi"); // ini sengaja dobel buat ngetes TreeSet-nya
        daftarBuku.add("Perahu Kertas");  // ini juga dobel

        System.out.println("Daftar Buku:");
        
        // nge-print daftar bukunya satu-satu pakai Iterator sesuai materi
        int nomor = 1;
        for (Iterator<String> iterator = daftarBuku.iterator(); iterator.hasNext();) {
            String buku = iterator.next();
            System.out.println(nomor + ". " + buku);
            nomor++;
        }
    }
}