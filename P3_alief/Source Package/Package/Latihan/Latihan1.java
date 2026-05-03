import java.util.Scanner; // 1. Import library

public class Latihan1 {
    public static void main(String[] args) {
        // 2. Membuat objek Scanner
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Masukkan nama Anda: ");
        String nama = keyboard.nextLine(); // Mengambil input teks

        System.out.print("Masukkan usia Anda: ");
        int usia = keyboard.nextInt(); // Mengambil input angka

        // 3. Menampilkan Output
        System.out.println("--- Data Pengguna ---");
        System.out.println("Nama: " + nama);
        System.out.println("Usia: " + usia + " tahun");
        
        keyboard.close(); // Menutup scanner (opsional tapi disarankan)
    }
}