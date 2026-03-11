/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Resepsionis;

/**
 *
 * @author Lab Informatika
 */
public class Tamu {
    public String nik;
    public String namaLengkap;
    public String nomorTelepon;
    
    public Tamu(String nik, String namaLengkap, String nomorTelepon){
        this.nik = nik;
        this.namaLengkap = namaLengkap;
        this.nomorTelepon = nomorTelepon;
    }
    
    public String getInfoTamu(){
        return nik + " " + namaLengkap + " " + nomorTelepon;
    }
}
