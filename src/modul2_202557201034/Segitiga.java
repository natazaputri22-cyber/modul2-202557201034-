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
public class Segitiga {
    public static double hitungLuas(double a, double t) {
        return 0.5*a*t;
    }
    
    public static void main(String[] args){
        double a = Double.parseDouble(JOptionPane.showInputDialog("Masukkan Alas: "));
        double t = Double.parseDouble(JOptionPane.showInputDialog("Masukkan Tinggi: "));
        double luas = hitungLuas(a, t);
        
     JOptionPane.showMessageDialog(null, "Luas Segitiga = " + luas);
    }
    
}
