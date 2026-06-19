package tugas_bagian3;

// Nama: Meisheila Leluni Kuswoyo
// NPM: 2410010276

public class MainTugas {
    public static void main(String[] args) {
        String[] kategori = {"Elektronik", "Makanan", "Alat Tulis"};
        System.out.println("== Daftar Kategori ==");
        for (String k : kategori) {
            System.out.println("- " + k);
        }
        System.out.println();

        Gudang gudang = new Gudang("barang.txt");
        gudang.tambahBarang(new Barang("Kabel USB", 25000, 50));
        gudang.tambahBarang(new Barang("Mie Instan", 3500, 200));
        gudang.tambahBarang(new Barang("Pulpen", 2000, 150));
        gudang.tambahBarang(new Barang("Mouse", 75000, 30));
        gudang.tambahBarang(new Barang("Buku Tulis", 5000, 100));

        gudang.tampilkanSemua();
        gudang.simpanKeBerkas();
        System.out.println();

        Gudang gudangLain = new Gudang("barang.txt");
        gudangLain.muatDariBerkas();
        gudangLain.tampilkanSemua();
        System.out.println("Total nilai persediaan: Rp" + gudangLain.totalNilai());
    }
}