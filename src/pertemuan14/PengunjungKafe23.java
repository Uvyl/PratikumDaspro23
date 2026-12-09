package pertemuan14;

public class PengunjungKafe23 {
    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }
    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
    System.out.println("Nomor Meja: " +nomorMeja);
    System.out.println("Daftar Nama Pengunjung:");
    for (String nama : namaPengunjung) {
        System.out.println("- " + nama);
    }
}
    public static void main(String[] args) {
    String[] tamu = {"Ali", "Budi", "Citra"};
    daftarPengunjung(5, "Doni", "Eti", "Fahmi", "Galih");

        int total1 = hitungTotalBelanja(15000);
        int total3 = hitungTotalBelanja(15000, 20000, 22000);
        int total5 = hitungTotalBelanja(15000, 20000, 22000, 12000, 10000);

        System.out.println("Total belanja (1 argumen)  : Rp" + total1);
        System.out.println("Total belanja (3 argumen)  : Rp" + total3);
        System.out.println("Total belanja (5 argumen)  : Rp" + total5);
    }
}
