package pertemuan13;

import java.util.Scanner;

public class Siakad23 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Masukkan jumlah Mahasiswa: ");
    int jumlahMhs = sc.nextInt();
    System.out.println("Masukkan jumlah Mata kuliah: ");
    int jumlahMatkul = sc.nextInt();
    int[][] nilai = new int [jumlahMhs][jumlahMatkul];

    for (int i = 0; i < nilai.length; i++) {
        System.out.println("Input nilai mahasiswa ke- " + (i+1));
        double totalPerSiswa = 0;

        for (int j = 0; j < nilai[i].length; j++) {
            System.out.println("Input Nilai mata kuliah" + (j+1)+ ":");
            nilai [i][j] = sc.nextInt();
            totalPerSiswa += nilai[i][j];
        }
        System.out.println("Nilai Rata-rata: " +totalPerSiswa/nilai[i].length);

    }
    System.out.println("\n =====================================");
    System.out.println("Rata-rata nilai setiap mata kuliah: ");

    for (int j = 0; j < jumlahMatkul; j++) {
            double totalPermatkul = 0;

    for (int i = 0; i < jumlahMhs; i++) {
                totalPermatkul += nilai[i][j];
            }
            System.out.println("Mata Kuliah "+(j+1)+": " + totalPermatkul/jumlahMhs );
        }
    }

}
