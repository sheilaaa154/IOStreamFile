package tugas_bagian1;

import java.io.File;
import java.io.IOException;

public class Nomor3 {
    public static void main(String[] args) {
        File berkasSementara = new File("sementara.txt");
        try {
            berkasSementara.createNewFile();
            System.out.println("Setelah dibuat, ada: " + berkasSementara.exists());
            berkasSementara.delete();
            System.out.println("Setelah dihapus, ada: " + berkasSementara.exists());
        } catch (IOException e) {
            System.out.println("Kesalahan: " + e.getMessage());
        }
    }
}