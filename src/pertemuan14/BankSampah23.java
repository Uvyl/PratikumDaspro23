package pertemuan14;

import java.util.Scanner;

public class BankSampah23 {
    static Scanner input = new Scanner(System.in);

    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = input.nextDouble();
        }
        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        for (int i = 0; i < setoran.length; i++) {
            System.out.printf("Nasabah ke-%d: %.2f kg%n", i + 1, setoran[i]);
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double berat : setoran) {
            total += berat;
        }
        return total;
    }

    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int indeksMax = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[indeksMax]) {
                indeksMax = i;
            }
        }
        return indeksMax;
    }

    public static void main(String[] args) {
        System.out.print("Masukkan jumlah nasabah (N): ");
        int n = input.nextInt();

        double[] setoran = inputSetoran(n);

        System.out.println("\n=== Data Setoran ===");
        tampilSetoran(setoran);

        System.out.printf("%nTotal setoran seluruh nasabah: %.2f kg%n", totalSetoran(setoran));

        double hargaPerKg = 3000;
        System.out.println("\n=== Saldo Nasabah (Rp3.000 per kg) ===");
        for (int i = 0; i < setoran.length; i++) {
            double saldo = hitungSaldo(setoran[i], hargaPerKg);
            System.out.printf("Nasabah ke-%d: Rp%.2f%n", i + 1, saldo);
        }

        int terbanyak = nasabahTerbanyak(setoran);
        System.out.printf("%nNasabah dengan setoran terbanyak: nasabah ke-%d (%.2f kg)%n",
                terbanyak + 1, setoran[terbanyak]);
    }
}