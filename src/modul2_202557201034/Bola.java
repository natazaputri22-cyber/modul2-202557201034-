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
public class Bola {
    public double hitungVolume(double r){
        return (4.0/3)*Math.PI*Math.pow(r,3);
    }
    
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        Bola bl = new Bola();
        System.out.print("Masukkan jari-jari: ");
        double r = input.nextDouble();
        double volume = bl.hitungVolume(r);
        System.out.println("Volume Bola = " + volume);
    }
    
}
