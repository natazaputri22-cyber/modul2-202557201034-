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
public class Kerucut {
    public double hitungVolume(double r,double t){
        return (1.0/3)*Math.PI*r*r*t;
    }
    
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        Kerucut kr = new Kerucut();
        System.out.print("Masukkan jari-jari: ");
        double r = input.nextDouble();
        System.out.print("Masukkan tinggi: ");
        double t = input.nextDouble();
        double volume = kr.hitungVolume(r, t);
        System.out.println("Volume Kerucut = " + volume);
    }
    
}
