package Latihan;

import java.util.Scanner;

public class Latihan3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Deklarasi Variabel
        double makan, transport, belanja;
        double totalSebelumDiskon, besarDiskon, totalAkhir;
        double persenDiskon = 0.10;

        // S1
        System.out.print("Masukkan biaya Makan     : ");
        makan = input.nextDouble();

        System.out.print("Masukkan biaya Transport : ");
        transport = input.nextDouble();

        System.out.print("Masukkan biaya Belanja   : ");
        belanja = input.nextDouble();

        // P1
        totalSebelumDiskon = makan + transport + belanja;
        besarDiskon = totalSebelumDiskon * persenDiskon;
        totalAkhir = totalSebelumDiskon - besarDiskon;

        // S2
        System.out.printf("Total Pengeluaran Sebelum Diskon : Rp %,.0f\n", totalSebelumDiskon);
        System.out.printf("Besar Diskon Yang di Dapat : Rp %,.0f\n", besarDiskon);
        System.out.println("----------------------------------------");
        System.out.printf("Total Pembayaran Setelah Diskon : Rp %,.0f\n", totalAkhir);

        input.close();
    }
}