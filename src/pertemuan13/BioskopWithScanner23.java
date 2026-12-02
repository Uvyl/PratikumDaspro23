package pertemuan13;

import java.util.Scanner;

public class BioskopWithScanner23 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int baris, kolom, menu;
    String nama, pilihan;
    String[][] penonton = new String[4][2];

    while (true) {
    System.out.println("MENU BIOSKOP");
    System.out.println("1. Input Data Penonton");
    System.out.println("2.Tampilkan Daftar Penonton");
    System.out.println("3.Exit");
    System.out.print("Pilih menu: ");
    menu = sc.nextInt();
    sc.nextLine();

    switch(menu) {
        case 1: 
        while (true) {
            System.out.print("Masukkan  nama: ");
            nama = sc.nextLine();
            System.out.print("Masukkan baris: ");
            baris = sc.nextInt();
            System.out.print("Masukkan Kolom: ");
            kolom = sc.nextInt();
            sc.nextLine();

            if ( baris < 1 || baris > penonton.length || kolom < 1 || kolom > penonton[[0].length]) {
                System.out.println("Baris atau kolom tidak tersedia");
                continue;
            } if (penonton[baris - 1][kolom - 1 ] != null) {
                System.out.println("Kursi sudah terisi oleh" + penonton[baris - 1][kolom - 1] + "Silahkan pilih kursi lain.");
                continue;
            }
            break;

            penonton[baris - 1][kolom - 1] = nama;   

            System.out.print("Input penonton lainnya? (y/n): ");
            pilihan = sc.nextLine();

             if (pilihan.equalsIgnoreCase("n")) {
                break;
            }
        }
            break;

        case 2 : 
        System.out.println("Daftar Penonton");
        for (int i = 0; i < penonton.length; i++) {
            for (int j = 0; j < penonton.length; j++) {
                String isi = (penonton[1][j] == null) ? "***" : penonton[i][j];
                System.out.println("Baris " + (i +1) + ", kolom " + (j + 1) + ": " + isi);
            }
        }
            break;

        case 3 :
            System.out.println("Keluar dari menu, Terimakasih!");
            sc.close();
            return;
            
        default: 
        System.out.println("menu tidak tersedia");
    }  
        }
    }
}
