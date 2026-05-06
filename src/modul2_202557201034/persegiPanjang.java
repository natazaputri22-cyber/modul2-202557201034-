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
public class persegiPanjang {
    public static double hitungLuas(double p, double l){
        return p*l;
    }
    
    public static void main(String[] args){
        double p = Double.parseDouble(JOptionPane.showInputDialog("Masukkan Panjang: "));
        double l = Double.parseDouble(JOptionPane.showInputDialog("Masukkan Lebar: "));
        double luas = hitungLuas(p, l);
        
        JOptionPane.showMessageDialog(null, "Luas Persegi Panjang = " + luas);
    }
    
}
