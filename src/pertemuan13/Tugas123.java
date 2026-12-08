package pertemuan13;

import java.util.Scanner;

public class Tugas123 {
    public static void main(String[] args) {
        Scanner galih = new Scanner(System.in);

        int jumlahResponden = 10;
        int jumlahPertanyaan = 6;
        int[][] data = new int[jumlahResponden][jumlahPertanyaan];

        for (int i = 0; i < jumlahResponden; i++) {
            System.out.println("Responden " + (i + 1));
            for (int j = 0; j < jumlahPertanyaan; j++) {
                int nilai;
                do {
                    System.out.print("  Pertanyaan " + (j + 1) + " (1-5): ");
                    nilai = galih.nextInt();
                    if (nilai < 1 || nilai > 5) {
                        System.out.println("  Nilai harus 1 sampai 5!");
                    }
                } while (nilai < 1 || nilai > 5);
                data[i][j] = nilai;
            }
        }

        System.out.println("\n=== Rata-rata per Responden ===");
        for (int i = 0; i < jumlahResponden; i++) {
            int sum = 0;
            for (int j = 0; j < jumlahPertanyaan; j++) {
                sum = sum + data[i][j];
            }
            double avg = (double) sum / jumlahPertanyaan;
            System.out.printf("Responden %d : %.2f%n", i + 1, avg);
        }

        System.out.println("\n=== Rata-rata per Pertanyaan ===");
        for (int j = 0; j < jumlahPertanyaan; j++) {
            int sum = 0;
            for (int i = 0; i < jumlahResponden; i++) {
                sum = sum + data[i][j];
            }
            double avg = (double) sum / jumlahResponden;
            System.out.printf("Pertanyaan %d : %.2f%n", j + 1, avg);
        }

        int total = 0;
        for (int i = 0; i < jumlahResponden; i++) {
            for (int j = 0; j < jumlahPertanyaan; j++) {
                total = total + data[i][j];
            }
        }
        double avgKeseluruhan = (double) total / (jumlahResponden * jumlahPertanyaan);
        System.out.println("\n=== Rata-rata Keseluruhan ===");
        System.out.printf("Rata-rata : %.2f%n", avgKeseluruhan);

        galih.close();
    }
}
