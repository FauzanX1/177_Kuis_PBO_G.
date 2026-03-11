/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Resepsionis;


/**
 *
 * @author Lab Informatika
 */
public abstract class Reservasi {
    protected String kodeReservasi;
    protected Tamu tamu;
    protected double lamaMenginap;
    
  
    public Reservasi(String kodeBooking, Tamu tamu, double lamaMenginap) throws DataReservasiInvalidException{
        if(lamaMenginap <= 0){
            throw new DataReservasiInvalidException("Lama menginap tidak boleh kosong");
        }
        if(kodeBooking.startsWith("HTL")){
            throw new DataReservasiInvalidException("Kode Booking wajib diawali dengan 'HTL'");
            
        }
        
        this.kodeReservasi = kodeBooking;
        this.tamu = tamu;
        this.lamaMenginap = lamaMenginap;
    }
    
    public abstract double hitungTotalHarga();
    
    public String getKodeReservasi(){return kodeReservasi;}
    public Tamu getTamu(){return tamu;}
}
