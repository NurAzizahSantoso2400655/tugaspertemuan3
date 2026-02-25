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

public class No1_NurAzizahSantoso_Ganjil {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan karakter pertama: ");
        char c1 = input.next().charAt(0);

        System.out.print("Masukkan karakter kedua: ");
        char c2 = input.next().charAt(0);

        System.out.print("Masukkan karakter ketiga: ");
        char c3 = input.next().charAt(0);

        boolean vokal1 = (c1 == 'a' || c1 == 'i' || c1 == 'u' || c1 == 'e' || c1 == 'o');
        boolean vokal2 = (c2 == 'a' || c2 == 'i' || c2 == 'u' || c2 == 'e' || c2 == 'o');
        boolean vokal3 = (c3 == 'a' || c3 == 'i' || c3 == 'u' || c3 == 'e' || c3 == 'o');

        if (!vokal1 && vokal2 && !vokal3) {
            System.out.println("Memenuhi pola Konsonan-Vokal-Konsonan");
        } else {
            System.out.println("Tidak memenuhi pola");
        }

        input.close();
    }
}
