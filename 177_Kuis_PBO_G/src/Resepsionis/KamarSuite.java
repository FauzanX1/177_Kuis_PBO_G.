/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Resepsionis;

/**
 *
 * @author Lab Informatika
 */
public class KamarSuite extends Reservasi implements LayananKelas{
    public KamarSuite(String kodeBooking, Tamu tamu, double lamaMenginap) throws DataReservasiInvalidException{
        super(kodeBooking, tamu, lamaMenginap);
    }
    
    @Override
     public String getFasilitas(){
        return "Sarapan prasmanan & Akses Kolam Renang VIP";
    }
     
    @Override
     public double hitungTotalHarga(){
        return lamaMenginap * 1000000;
    }
    
}
