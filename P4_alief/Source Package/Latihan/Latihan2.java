package Latihan;

import java.util.Scanner;

public class Latihan2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Deklarasi Variabel
        double makan, transport, belanja, total;
        double presenMakan, presenTransport, presenBelanja;

        // S1
        System.out.print("Makan: ");
        makan = input.nextDouble();

        System.out.print("Transport: ");
        transport = input.nextDouble();

        System.out.print("Belanja: ");
        belanja = input.nextDouble();

        // P1 Total
        total = makan + transport + belanja;

        // Presentase
        presenMakan = (makan / total) * 100;
        presenTransport = (transport / total) * 100;
        presenBelanja = (belanja / total) * 100;

        // S2
        System.out.println("Total Pengeluaran : Rp " + total);
        System.out.println("-------------------------------------");
        
        // S2 Presentase
        System.out.printf("Persentase Makan     : %.1f%%\n", presenMakan);
        System.out.printf("Persentase Transport : %.1f%%\n", presenTransport);
        System.out.printf("Persentase Belanja   : %.1f%%\n", presenBelanja);

        input.close();
    }
}