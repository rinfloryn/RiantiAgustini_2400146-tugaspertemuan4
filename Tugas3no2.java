package com.mycompany.tugas3;

import java.util.Scanner;

public class Tugas3no2 {
    public static void main(String[] args) {
        
        // ================= INPUT =================
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan batas awal: ");
        int batasAwal = input.nextInt();  // Menyimpan nilai batas awal
        
        System.out.print("Masukkan batas akhir: ");
        int batasAkhir = input.nextInt(); // Menyimpan nilai batas akhir
        
        
        // ================= PROSES =================
        int jumlah = 0;  // Variabel untuk menyimpan total jumlah bilangan genap
        
        for (int i = batasAwal; i <= batasAkhir; i++) {
            if (i % 2 == 0) {   // Mengecek apakah bilangan genap
                jumlah += i;   // Menjumlahkan bilangan genap
            }
        }
        
        
        // ================= OUTPUT =================
        System.out.println("Jumlah deret bilangan genap dari " 
                + batasAwal + " sampai " + batasAkhir + " adalah: " + jumlah);
    }
}