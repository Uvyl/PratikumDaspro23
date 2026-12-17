package pertemuan15;

import java.util.Scanner;

public class Pegawai23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah pegawai: ");
        int jumlah = sc.nextInt();
        sc.nextLine();

        String[] nama = new String[jumlah];
        int[][] jamKerja = new int[jumlah][5];
        int[] totalHari = new int[5];

        // Input data
        for (int i = 0; i < jumlah; i++) {
            System.out.print("\nNama pegawai ke-" + (i + 1) + ": ");
            nama[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {
                System.out.print("Jam kerja hari " + (j + 1) + ": ");
                jamKerja[i][j] = sc.nextInt();

                while (jamKerja[i][j] < 0 || jamKerja[i][j] > 12) {
                    System.out.println("Jam tidak valid, ulangi!");
                    System.out.print("Jam kerja hari " + (j + 1) + ": ");
                    jamKerja[i][j] = sc.nextInt();
                }
            }
            sc.nextLine();
        }

        // Proses per pegawai (per baris)
        System.out.println("\n=== REKAP PEGAWAI ===");
        for (int i = 0; i < jumlah; i++) {
            int total = 0;
            for (int j = 0; j < 5; j++) {
                total += jamKerja[i][j];
                totalHari[j] += jamKerja[i][j];
            }

            int terbanyak = cariJamTerbanyak(jamKerja[i]);
            String status = tentukanStatusLembur(total);

            System.out.println(nama[i] + ": total " + total + ", terbanyak "
                    + terbanyak + ", " + status);
        }

        // Total per hari (per kolom)
        System.out.println("\n=== TOTAL PER HARI ===");
        int hariTertinggi = 0;
        for (int j = 0; j < 5; j++) {
            System.out.println("Hari " + (j + 1) + ": " + totalHari[j]);
            if (totalHari[j] > totalHari[hariTertinggi]) {
                hariTertinggi = j;
            }
        }
        System.out.println("Hari tertinggi: hari " + (hariTertinggi + 1));
    }

    public static int cariJamTerbanyak(int[] jam) {
        int terbanyak = jam[0];
        for (int i = 1; i < jam.length; i++) {
            if (jam[i] > terbanyak) {
                terbanyak = jam[i];
            }
        }
        return terbanyak;
    }

    public static String tentukanStatusLembur(int total) {
        if (total > 40) {
            return "LEMBUR";
        }
        return "TIDAK LEMBUR";
    }
}
