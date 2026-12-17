package pertemuan15;

import java.util.Scanner;

public class NilaiMhs23 {
    static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        double na = 0.35 * kuis + 0.15 * uts + 0.3 * uas + 0.2 * rataTugas;
        return na;
    }

    static String tentukanStatus(double na) {
        String status = "";
        if (na > 50) {
            status = "LULUS";
        } else {
            status = "TIDAK LULUS";
        }
        return status;
    }

    public static void main(String[] args) {
        Scanner galih = new Scanner(System.in);
        double kuis, uts, uas, totalTugas, rataTugas, na;
        double[] tugas = new double[5];
        int jumlahMhs = 0, jumlahLulus = 0, jumlahTidakLulus = 0;
        String status;
        String tambah;

        do {
            totalTugas = 0;

            System.out.print("\nMasukkan nama mahasiswa: ");
            String namaMhs = galih.nextLine();

            do {
                System.out.print("Input nilai kuis: ");
                kuis = galih.nextDouble();
                if (kuis < 0 || kuis > 100) {
                    System.out.println("Nilai tidak valid!");
                }
            } while (kuis < 0 || kuis > 100);

            do {
                System.out.print("Input nilai uts: ");
                uts = galih.nextDouble();
                if (uts < 0 || uts > 100) {
                    System.out.println("Nilai tidak valid!");
                }
            } while (uts < 0 || uts > 100);

            do {
                System.out.print("Input nilai uas: ");
                uas = galih.nextDouble();
                if (uas < 0 || uas > 100) {
                    System.out.println("Nilai tidak valid!");
                }
            } while (uas < 0 || uas > 100);

            for (int i = 0; i < tugas.length; i++) {
                do {
                    System.out.print("Masukkan nilai tugas " + (i + 1) + ": ");
                    tugas[i] = galih.nextDouble();
                    if (tugas[i] < 0 || tugas[i] > 100) {
                        System.out.println("Nilai tidak valid!");
                    }
                } while (tugas[i] < 0 || tugas[i] > 100);

                totalTugas += tugas[i];
            }
            galih.nextLine(); // buang sisa Enter setelah input angka

            rataTugas = totalTugas / tugas.length;
            na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            status = tentukanStatus(na);

            System.out.println("Nama: " + namaMhs);
            System.out.println("Rata-rata tugas: " + rataTugas);
            System.out.println("Nilai akhir: " + na);
            System.out.println("Status: " + status);

            jumlahMhs++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.print("Tambah mahasiswa? (y/t): ");
            tambah = galih.nextLine();
        } while (tambah.equalsIgnoreCase("y"));

        System.out.println("\nJumlah mahasiswa: " + jumlahMhs);
        System.out.println("Jumlah mahasiswa lulus: " + jumlahLulus);
        System.out.println("Jumlah mahasiswa tidak lulus: " + jumlahTidakLulus);
    }
}
