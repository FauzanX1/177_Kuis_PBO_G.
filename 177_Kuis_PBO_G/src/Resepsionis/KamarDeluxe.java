/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Resepsionis;

/**
 *
 * @author Lab Informatika
 */
public class KamarDeluxe extends Reservasi implements LayananKelas {
        public KamarDeluxe(String kodeBooking, Tamu tamu, double lamaMenginap) throws DataReservasiInvalidException{
        super(kodeBooking, tamu, lamaMenginap);
    }
        
        @Override
    public String getFasilitas(){
        return "Sarapan prasmanan";
    }
    
        @Override
    public double hitungTotalHarga(){
        return lamaMenginap * 700000;
    }
}
