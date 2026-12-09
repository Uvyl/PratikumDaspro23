package pertemuan14;

import java.util.Scanner;

public class Kafe23 {
    public static int hitungTotalHargaNoAbsen(int pilihanMenu, int banyakItem) {
    int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

    int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
    return hargaTotal;
}
    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int diskon = 0;

        if (kodePromo.equals("DISKON50")) {
            diskon += total * 50 / 100;
        } else if (kodePromo.equals("DISKON30")) {
            diskon += total * 30 / 100;
        } else {
            System.out.println("Kode promo invalid");
        }

        if (isMember) {
            diskon += total * 10 / 100;
        }

        return diskon;
    }
    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
    System.out.println("Selamat datang, " + namaPelanggan + "!");
    if (isMember) {
        System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
    }
    if (jamKunjung >= 14 && jamKunjung <= 16) {
        System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
    }

    System.out.println("===== MENU RESTO KAFE =====");
    System.out.println("1. Kopi Hitam - Rp 15,000");
    System.out.println("2. Cappuccino - Rp 20,000");
    System.out.println("3. Latte - Rp 22,000");
    System.out.println("4. Teh Tarik - Rp 12,000");
    System.out.println("5. Roti Bakar - Rp 10,000");
    System.out.println("6. Mie Goreng - Rp 18,000");
    System.out.println("==========================");
    System.out.println("Silakan pilih menu yang Anda inginkan.");
    
    }
    public static void main(String[] args) {
     Scanner galih = new Scanner(System.in);
    
    System.out.println("Masukkan nama pelanggan: ");
    String nama = galih.nextLine();
    
    System.out.println("Apakah member? (y/n): ");
    String jawab = galih.nextLine();
    boolean member = jawab.equalsIgnoreCase("y");

    System.out.println("Masukkan jam kunjung (0-23)");
    int jam = galih.nextInt();

    Menu(nama, member, jam );
     System.out.print("\nBerapa jenis menu yang ingin dipesan? ");
        int jumlahJenis = galih.nextInt();

        int totalHarga = 0;
        int pesananKe = 1;

        while (pesananKe <= jumlahJenis) {
            System.out.println("\nPesanan ke-" + pesananKe);
            System.out.print("Masukkan nomor menu yang ingin Anda pesan: ");
            int pilihanMenu = galih.nextInt();

            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
                continue;
            }
            
    System.out.print("Masukkan jumlah item yang ingin dipesan: ");
    int banyakItem = galih.nextInt();

    totalHarga += hitungTotalHargaNoAbsen(pilihanMenu, banyakItem);
    pesananKe++;
        }
    galih.nextLine();
    System.out.print("\nMasukkan kode promo: ");
    String kodePromo = galih.nextLine();

    int diskon = hitungDiskon(totalHarga, kodePromo, member);
    int totalBayar = totalHarga - diskon;

    System.out.println("\nTotal harga     : Rp" + totalHarga);
    System.out.println("Besar diskon    : Rp" + diskon);
    System.out.println("Total dibayar   : Rp" + totalBayar);
}

}
