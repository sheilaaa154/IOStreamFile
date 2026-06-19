package tugas_bagian1;

import java.io.File;

public class Nomor2 {
    public static void main(String[] args) {
        File folderArsip = new File("arsip");
        if (folderArsip.exists()) {
            System.out.println("Folder arsip sudah ada sebelumnya.");
        } else {
            boolean berhasil = folderArsip.mkdir();
            System.out.println(berhasil ? "Folder arsip berhasil dibuat." : "Folder arsip gagal dibuat.");
        }
    }
}