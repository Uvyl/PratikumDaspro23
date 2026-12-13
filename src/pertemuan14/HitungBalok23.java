package pertemuan14;

import java.util.Scanner;

public class HitungBalok23 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int p, l, t, L, vol;

        System.out.println("Masukkan panjang: ");
        p = input.nextInt();

        System.out.println("Masukkan Lebar: ");
        l = input.nextInt();

        System.out.println("Masukkan tinggi:  ");
        t = input.nextInt();

        L = p * l; 
        L = hitungLuas(p, L);
        System.out.println("Luas Persegi panjang adalah: " + L);
        vol = p *l * t;
        vol = hitungVolume(t, L, vol);
        System.out.println("Volume balok adalah: " + vol);
    }
    static int hitungLuas(int pjg, int lb) {
        int luas = pjg * lb;
        return luas; 
    }
    static int hitungVolume (int tinggi, int a, int b){
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }
    
}

