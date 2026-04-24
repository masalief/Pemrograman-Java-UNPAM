import java.util.Scanner;

public class latihan2 {
    public static void main(String[] args) {

        Scanner input = new Scanner (System.in);

        String nama; 
        int usia;

        System.out.print("Input Nama: ");
        nama = input.nextLine();

        System.out.print("Input Usia: ");
        usia = input.nextInt();

        System.out.println("Halo Nama Saya " + nama + " " + "Usia Saya " + usia + " tahun.");

        if (usia >= 17) {
            System.out.println("Saya sudah bisa membuat SIM");
        } else {
            System.out.println("Saya belum bisa membuat SIM");
        }

        input.close();
        
    }

}