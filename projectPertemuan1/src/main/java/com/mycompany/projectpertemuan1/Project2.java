package com.mycompany.projectpertemuan1;

import java.util.Scanner;

public class Project2 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int uang;
        boolean hujan;

        // Input
        System.out.print("Masukkan jumlah uang: ");
        uang = input.nextInt();

        System.out.print("Apakah sedang hujan? (true/false): ");
        hujan = input.nextBoolean();

        // Proses
        if ((uang > 5000) && (!hujan)) {
            System.out.println("Anda pergi membeli gorengan.");
        } else {
            System.out.println("Anda tidak jadi membeli gorengan.");
        }

        input.close();
    }
}
