/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul2_202557201034;

/**
 *
 * @author User
 */
public class Method {
    
    /**
     * @param args the command line arguments 
     */
    public static void main(String[] args){
        //TODO code application logic here 
        Method ml = new Method();
        ml.iniMethod("Natasza", "12345", "SI", "2");
        System.out.println(ml.luasPP(6, 7));
    }
    void iniMethod(String nama, String nim,String prodi, String semester){
     System.out.println("Nama : " +nama);
     System.out.println("NIM : " +nim);
     System.out.println("Prodi : " +prodi);
     System.out.println("Semester : " +semester);
    }
    String iniMethodlama(String nama){
        return nama;
    }
    double luasPP(double panjang, double lebar){
        double luas = panjang*lebar;
        return luas;
    }
    
}
