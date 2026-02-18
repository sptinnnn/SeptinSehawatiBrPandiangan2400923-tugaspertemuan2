package com.mycompany.projectpertemuan1;

import java.util.Scanner;

public class ProjectPertemuan1 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int a, b, c;

        // Input
        System.out.print("Masukkan bilangan pertama: ");
        a = input.nextInt();

        System.out.print("Masukkan bilangan kedua: ");
        b = input.nextInt();

        System.out.print("Masukkan bilangan ketiga: ");
        c = input.nextInt();

        // Proses
        int tambah = a + b + c;
        int kurang = a - b - c;
        int kali = a * b * c;

        double bagi;
        if (b != 0 && c != 0) {
            bagi = (double) a / b / c;
        } else {
            bagi = 0;
        }

        // Output
        System.out.println("\n=== HASIL OPERASI ===");
        System.out.println("Penjumlahan : " + tambah);
        System.out.println("Pengurangan : " + kurang);
        System.out.println("Perkalian   : " + kali);

        if (b != 0 && c != 0) {
            System.out.println("Pembagian   : " + bagi);
        } else {
            System.out.println("Pembagian   : Tidak bisa dibagi dengan nol");
        }

        input.close();
    }
}
