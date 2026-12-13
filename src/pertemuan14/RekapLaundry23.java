package pertemuan14;

import java.util.Scanner;

public class RekapLaundry23 {
    static Scanner galih = new Scanner(System.in);

    static void inputData(int[][] data, String[] layanan, String[] hari) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("Layanan " + layanan[i] + ":");
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  Berat cucian " + hari[j] + " (kg): ");
                data[i][j] = galih.nextInt();
            }
        }
    }

    static void tampilData(int[][] data, String[] layanan, String[] hari) {
        System.out.printf("%-14s", "Layanan");
        for (int j = 0; j < hari.length; j++) {
            System.out.printf("%10s", hari[j]);
        }
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-14s", layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%10d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void tampilLayananTertinggi(int[][] data, String[] layanan) {
        int idxMax = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idxMax)) {
                idxMax = i;
            }
        }
        System.out.println("Layanan dengan total berat tertinggi: "
                + layanan[idxMax] + " (" + totalPerLayanan(data, idxMax) + " kg)");
    }

    static int totalPerHari(int[][] data, int idxHari) {
        int total = 0;
        for (int i = 0; i < data.length; i++) {
            total += data[i][idxHari];
        }
        return total;
    }

    static int hariTersibuk(int[][] data) {
        int idxMax = 0;
        for (int j = 1; j < data[0].length; j++) {
            if (totalPerHari(data, j) > totalPerHari(data, idxMax)) {
                idxMax = j;
            }
        }
        return idxMax;
    }

    static void hitungPendapatan(int[][] data, String[] layanan, int[] harga) {
        int totalPendapatan = 0;
        for (int i = 0; i < data.length; i++) {
            int berat = totalPerLayanan(data, i);
            int pendapatan = berat * harga[i];
            System.out.printf("%-13s: %d kg x Rp%d = Rp%d%n", layanan[i], berat, harga[i], pendapatan);
            totalPendapatan += pendapatan;
        }
        System.out.println("Total pendapatan: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
        int[] harga = {6000, 8000, 5000, 12000};
        String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
        int[][] data = new int[layanan.length][hari.length];

        inputData(data, layanan, hari);

        System.out.println("\n=== Rekap Berat Cucian (kg) ===");
        tampilData(data, layanan, hari);

        System.out.println("\n=== Total Berat per Layanan ===");
        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-13s: %d kg%n", layanan[i], totalPerLayanan(data, i));
        }
        tampilLayananTertinggi(data, layanan);

        int idxHari = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + hari[idxHari]
                + " (" + totalPerHari(data, idxHari) + " kg)");

        System.out.println("\n=== Pendapatan per Layanan ===");
        hitungPendapatan(data, layanan, harga);
    }
}