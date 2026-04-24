
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author LENOVO
 */
public class Latihan1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan kehadiran : ");
        int kehadiran = input.nextInt();
        
        System.out.print("Masukkan nilai akhir : ");
        double nilaiTotal = input.nextDouble();
        
        double validasi = 21*0.75;
        String grade = "";
        
        if(kehadiran >= validasi){
            if(nilaiTotal >= 80){
                grade = "A";
            }else if (nilaiTotal >= 70){
                grade = "B";
            }else if(nilaiTotal >= 60){
                grade = "C";
            }else if(nilaiTotal >= 55){
                grade = "D";
            }else {
                grade = "E";
            }
            
            System.out.println("<><><><><><><><><><><><><><>");
            System.out.println("Nilai : " + nilaiTotal);
            System.out.println("Grade : " + grade);
            
        } else {
            if(nilaiTotal >= 55){
                grade = "D";
                System.out.println("<><><><><><><><><><><><><><>");
                System.out.println("Nilai : " + nilaiTotal);
                System.out.println("Grade : " + grade);
            } else {
                System.out.println("Tidak lulus");
            }
        }
    }
}