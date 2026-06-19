package tugas_bagian2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Nomor3 {
    public static void main(String[] args) {
        int totalBaris = 0;
        try (BufferedReader pembaca = new BufferedReader(new FileReader("hari.txt"))) {
            while (pembaca.readLine() != null) {
                totalBaris++;
            }
            System.out.println("Total baris dalam hari.txt: " + totalBaris);
        } catch (IOException e) {
            System.out.println("Gagal membaca berkas: " + e.getMessage());
        }
    }
}