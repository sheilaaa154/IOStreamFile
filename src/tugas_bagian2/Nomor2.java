package tugas_bagian2;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Nomor2 {
    public static void main(String[] args) {
        String[] hariTambahan = {"Sabtu", "Minggu"};
        try (PrintWriter penulis = new PrintWriter(new FileWriter("hari.txt", true))) {
            for (String h : hariTambahan) {
                penulis.println(h);
            }
            System.out.println("Berhasil menambahkan " + hariTambahan.length + " hari baru.");
        } catch (IOException e) {
            System.out.println("Gagal menambah data: " + e.getMessage());
        }

        try (BufferedReader pembaca = new BufferedReader(new FileReader("hari.txt"))) {
            String baris;
            while ((baris = pembaca.readLine()) != null) {
                System.out.println("- " + baris);
            }
        } catch (IOException e) {
            System.out.println("Gagal membaca: " + e.getMessage());
        }
    }
}