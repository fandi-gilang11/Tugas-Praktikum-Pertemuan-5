import java.util.LinkedHashMap;
import java.util.Map;

public class Latihan3 {
    public static void main(String[] args) {
        // pakai LinkedHashMap biar urutan datanya pas diprint nggak ngacak
        Map<String, String> dataTech = new LinkedHashMap<>();
        
        // masukin pasangan data (Nama Perusahaan, Nama Developernya)
        dataTech.put("Microsoft", "Bill Gates");
        dataTech.put("Apple", "Steven Paul Jobs");
        dataTech.put("Linux", "Linux Benedict Torvalds");
        dataTech.put("Facebook", "Mark Zuckerberg");
        dataTech.put("Twitter", "Jack Dorsey");
        dataTech.put("Instagram", "Kevin Systrom");

        // proses nge-print isi Map-nya
        int nomor = 1;
        for (String key : dataTech.keySet()) {
            // ubah nama perusahaannya jadi huruf besar semua pakai toUpperCase
            String value = dataTech.get(key);
            System.out.println(nomor + ". " + key.toUpperCase() + " : " + value);
            nomor++;
        }
    }
}