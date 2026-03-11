/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg177_kuis_pbo_g;
import Resepsionis.*;
import java.util.InputMismatchException;
import java.util.Scanner;
        
/**
 *
 * @author Lab Informatika
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Reservasi[] antrean = new Reservasi[100];
        int jumlahSukses = 0;
        boolean isRunning = true;
        
        System.out.println("=== HOTEL RESEPSIONIS OOP ===");
        
        while (isRunning && jumlahSukses < 100) {
            System.out.println("\n --- Input Reservasi ke-" + (jumlahSukses + 1) + "---");
            try {
                System.out.println("Kode Booking (Awali 'HTL'): ");
                String kode = input.nextLine();
                
                System.out.println("NIK : ");
                String nik = input.nextLine();
                
                System.out.println("Nama Lengkap : ");
                String nama = input.nextLine();
                
                System.out.println("Nomor Telepon : ");
                String tlp = input.nextLine();
                
                System.out.println("Lama Menginap : ");
                double lama = input.nextDouble();
                
                System.out.println("Tipe (1=Std, 2=Dlx, 3=Ste): ");
                int tipe = input.nextInt();
                input.nextLine();
                
                Tamu tamu = new Tamu(nik, nama, tlp);
                
                if(tipe == 1){
                    antrean[jumlahSukses] = new KamarStandar(kode, tamu, lama);
                } else if(tipe == 2){
                    antrean[jumlahSukses] = new KamarDeluxe(kode, tamu, lama);
                } else if(tipe == 3){
                    antrean[jumlahSukses] = new KamarSuite(kode, tamu, lama);
                } else {
                    throw new DataReservasiInvalidException("Pilihan tipe kamar tidak terdaftar");
                }
                
                jumlahSukses++;
                System.out.println("[INFO] Reservasi berhasil dilakukan");
            } catch (DataReservasiInvalidException e) {
                System.out.println("\n[DITOLAK]" + e.getMessage());
            } catch (InputMismatchException e){
                System.out.println("\n[ERROR SYSTEM] Input harus berupa angka");
                input.nextLine();
            } catch (Exception e) {
                System.out.println("\n[FATAL] Kesalahan tak terduga");
                input.nextLine();
            }
            
            System.out.println("\nBuat Reservasi lain? (y/n)");
            if(input.NextLine().equalsIgnoreCase("n")){
                isRunning = false;
            }
        }
        
        System.out.println("==== Rekap Reservasi ====");
        
        if(jumlahSukses == 0){
            System.out.println("Belum ada yang reservasi");
        } else{
            for (int i = 0; i < jumlahSukses++){
                Reservasi r = antrean[i];
                
                System.out.println("Kode Reservasi : " + r.getKodeReservasi());
                System.out.println("Info Tamu : " + r.getTamu().getInfoTamu());
                
                System.out.println("Total Tagihan : Rp " + r.hitungTotalHarga());
                
                if(r instanceof LayananKelas){
                    LayananKelas fasilitas = (LayananKelas) r;
                    System.out.println("Fasilitas : ") + fasilitas.getFasilitas();
                }
                System.out.println("-------------------------");
            }
        }
        System.out.println("Reservasi berakhir");
        input.close();
    }
    
}
