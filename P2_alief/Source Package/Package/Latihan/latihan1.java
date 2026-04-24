import java.util.Scanner;

public class latihan1 {
    public static void main(String[] args) {

        Scanner input = new Scanner (System.in);

        String nama; 
        int usia;

        System.out.print("Input Nama: ");

        nama = input.nextLine();

        System.out.println("Nama: " + nama);
        System.out.print("Input Usia: ");

        usia = input.nextInt();

        System.out.println("Usia: " + usia);
        System.out.println("Nama Saya: " + nama + "\nUsia Saya: " + usia);

        input.close();
        
    }

}

// // ==========================================
// // METODE INPUT SCANNER PADA JAVA
// // ==========================================

// Comment : Tekan tombol shortcut Ctrl + /

// // next()          : Mengambil satu kata (berhenti jika ada spasi).
// // nextLine()      : Mengambil satu baris kalimat utuh (termasuk spasi).
// // nextInt()       : Mengambil angka bulat (Integer).
// // nextDouble()    : Mengambil angka desimal (Gunakan titik '.' atau koma ',' sesuai locale).
// // nextBoolean()   : Mengambil nilai true atau false.

// // ==========================================