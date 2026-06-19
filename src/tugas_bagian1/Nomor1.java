package tugas_bagian1;

import java.io.File;

public class Nomor1 {
    public static void main(String[] args) {
        File targetBerkas = new File("laporan.txt");
        if (targetBerkas.exists()) {
            System.out.println("Status: berkas laporan.txt ditemukan.");
            System.out.println("Ukuran berkas: " + targetBerkas.length() + " byte");
        } else {
            System.out.println("Status: berkas laporan.txt belum ada di folder project.");
        }
    }
}