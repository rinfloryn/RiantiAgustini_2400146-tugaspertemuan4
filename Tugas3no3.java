package com.mycompany.tugas3;

import java.util.Scanner;

public class Tugas3no3 {
    public static void main(String[] args) {
        
        // ================= INPUT =================
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan bilangan pertama : ");
        int a = input.nextInt();   // Menyimpan bilangan pertama
        
        System.out.print("Masukkan bilangan kedua : ");
        int b = input.nextInt();   // Menyimpan bilangan kedua
        
        
        // ================= PROSES =================
        int x = a;
        int y = b;
        int sisa;
        
        // Menggunakan algoritma Euclid
        while (y != 0) {
            sisa = x % y;
            x = y;
            y = sisa;
        }
        
        int pbb = x;  // Hasil PBB
        
        
        // ================= OUTPUT =================
        System.out.println("PBB dari " + a + " dan " + b + " adalah: " + pbb);
    }
}