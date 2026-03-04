package com.mycompany.tugas3;

import java.util.Scanner;

public class Tugas3 {
    public static void main(String[] args) {
        
        // ================= INPUT =================
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan jumlah pengulangan (N): ");
        int N = input.nextInt();  // Variabel untuk menyimpan jumlah pengulangan
        
        
        // ================= PROSES =================
        // Melakukan perulangan sebanyak N kali menggunakan for
        for (int i = 1; i <= N; i++) {
            System.out.println("Saya senang belajar bahasa Java");
        }
        
        
        // ================= OUTPUT =================
        // Output akan tampil sebanyak N kali sesuai input pengguna
        
    }
}