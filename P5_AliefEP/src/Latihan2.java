
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author LENOVO
 */
public class Latihan2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        String username = "admin";
        String password = "123";
        
        System.out.print("Masukkan Username : ");
        String inputUsername = input.nextLine();
        
        // abaikan huruf besar/kecil menggunakan .equalsIgnoreCase()
        // benar menggunakan.equals(), kesalahan menggunakan == untuk membandingkan String
        if(inputUsername.equals(username)){
            System.out.print("Masukkan Password : ");
            String inputPassword = input.nextLine();
            
            if(inputPassword.equals(password)){
                System.out.print("Selamat Datang!");
            } else{
                System.out.println("Login Gagal Password Salah!");
        } 
    } else{
            System.out.print("Login Gagal Username Salah!");
        }
      
        // resource leak
        input.close();
    }
}