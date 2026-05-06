/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul2_202557201034;

/**
 *
 * @author User
 */
import javax.swing.JOptionPane;
public class Lingkaran {
    public static double hitungLuas(double r){
        return Math.PI*r*r;
    }
    
    public static void main(String[] args){
        double r = Double.parseDouble(JOptionPane.showInputDialog("Masukkan Jari-jari: "));
        
        double luas = hitungLuas(r);
     JOptionPane.showMessageDialog(null, "Luas Lingkaran = " + luas);
    }
}
