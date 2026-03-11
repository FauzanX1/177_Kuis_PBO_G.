/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Resepsionis;

/**
 *
 * @author Lab Informatika
 */
public class KamarStandar extends Reservasi {
    public KamarStandar(String kodeBooking, Tamu tamu, double lamaMenginap) throws DataReservasiInvalidException{
        super(kodeBooking, tamu, lamaMenginap);
    }
    
    @Override
    public double hitungTotalHarga(){
        return lamaMenginap * 400000;
    }
    
}
