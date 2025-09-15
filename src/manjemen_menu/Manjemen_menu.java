/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package manjemen_menu;
import java.util.Scanner;

/**
 *
 * @author IQBAL
 */
public class Manjemen_menu {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try ( // TODO code application logic here
                Scanner input = new Scanner(System.in)) {
            int totalHarga = 0;
            int totalPorsi = 0;
            String daftarPesanan = "";
            
            while (true) {
                System.out.println("=== Menu Paket Makanan ===");
                System.out.println("1. Paket Ayam - Rp. 15.000");
                System.out.println("2. Paket Ikan - Rp. 20.000");
                System.out.println("3. Paket Daging - Rp. 30.000 (diskon Rp.5.000)");
                System.out.println("4. Paket Sayur - Rp. 10.000");
                System.out.println("0. Selesai & Lihat Total");
                System.out.println("Pilih paket (0-4): ");
                int pilihan = input.nextInt();
                
                if (pilihan == 0) {
                    break; //keluar dari loop jika input 0
                }
                
                String paket = "";
                int harga = 0;
                
                switch (pilihan) {
                    case 1 -> {
                        paket = "Paket Ayam";
                        harga = 15000;
                    }
                    case 2 -> {
                        paket = "Paket Ikan";
                        harga = 20000;
                    }
                    case 3 -> {
                        paket = "Paket Daging";
                        harga = 30000 - 5000; // ada potongan
                    }
                    case 4 -> {
                        paket = "Paket Sayur";
                        harga = 10000;
                    }
                    default -> {
                        System.out.print("Pilihan tidak tersedia.");
                        continue; // kembali ke awal loop
                    }
                    
                }
                
                System.out.print("Masukkan jumlah porsi untuk "+ paket +": ");
                int porsi = input.nextInt();
                
                int subtotal = harga * porsi;
                totalHarga += subtotal;
                totalPorsi += porsi;
                
                daftarPesanan += paket + " x" + porsi + " = Rp." + subtotal + "\n";
                
                System.out.println("Pesanan ditambahkan!\n");
            }
            
            System.out.println("\n=== Ringkasan Pesanan ===");
            System.out.print(daftarPesanan);
            System.out.println("Total Porsi: " + totalPorsi);
            System.out.println("Total Harga: Rp." + totalHarga);
        }
    }
}
        
    
    

