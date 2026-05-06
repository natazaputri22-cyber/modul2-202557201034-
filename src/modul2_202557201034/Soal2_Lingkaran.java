/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul2_202557201034;

/**
 *
 * @author User
 */
import java.util.Scanner;
public class Soal2_Lingkaran {
    public double luas_lingkaran(int diameter){
        int jari2 = diameter/2;
        double luas = Math.PI*Math.pow(jari2, 2);
        return luas;
    }
    
    public static void main(String[] args){
        Soal2_Lingkaran mt = new Soal2_Lingkaran();
        Scanner input = new Scanner (System.in);
        
        System.out.println("Masukkan jari linngkaran :\n");
        int jariLingkaran = input.nextInt();
        System.out.println("Luas Lingkaran : " + mt.luas_lingkaran(jariLingkaran));
        System.exit(0);
    }
}
