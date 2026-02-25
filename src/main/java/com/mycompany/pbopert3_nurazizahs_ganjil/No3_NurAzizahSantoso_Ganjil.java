/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pbopert3_nurazizahs_ganjil;

/**
 * ASUS
 * @author ASUS
 */
import java.util.Scanner;

public class No3_NurAzizahSantoso_Ganjil {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jam masuk (1-12): ");
        int masuk = input.nextInt();

        System.out.print("Masukkan jam keluar (1-12): ");
        int keluar = input.nextInt();

        int lama;

        if (keluar > masuk) {
            lama = keluar - masuk;
        } else {
            lama = (12 - masuk) + keluar;
        }

        System.out.println("Lama Bekerja " + lama + " Jam");

        input.close();
    }
}
