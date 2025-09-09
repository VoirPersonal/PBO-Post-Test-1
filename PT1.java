/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.pt1;
import java.util.Scanner;
import java.util.ArrayList;
/**
 *
 * @author VOIR
 */
public class PT1 {
    
    private static ArrayList<String[]> datasampah = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        while (true){
            System.out.println("====================");
            System.out.println("   BANK SAMPAH    ");
            System.out.println("=====================");
            System.out.println("1. Tambah data sampah");
            System.out.println("2. Lihat semua data sampah");
            System.out.println("3. Update data sampah");
            System.out.println("4. Hapus data sampah");
            System.out.println("5. Keluar");
            System.out.print("Masukkan pilihan anda (1-5): ");
            
            int pilih = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (pilih){
                case 1:
                    tambahdatasampah();
                    break;
                case 2:
                    lihatdatasampah();
                    break;
                case 3:
                    updatedatasampah();
                    break;
                case 4:
                    hapusdatasampah();
                    break;
                case 5:
                    System.out.println("Terimakasih telah menggunakan Bank Sampah!");
                    return;
                default:
                    System.out.println("Pilihan tidak valid! Silakan pilih 1-5.");
            }
        }
    }
    
    private static void tambahdatasampah(){
        System.out.print("Silahkan masukkan jenis sampah: ");
        String jenis = scanner.nextLine();
        
        System.out.print("Berapa Kilogram sampah anda: ");
        String berat = scanner.nextLine() + " Kg";
        
        datasampah.add(new String[]{jenis, berat});
        System.out.println();
        System.out.println("Data sampah sudah berhasil dimasukkan");
        System.out.println();
    }
    
    private static void lihatdatasampah(){
        if (datasampah.isEmpty()){
            System.out.println("Belum ada data sampah yang tersimpan.");
            System.out.println();
            return;
        }
        
        System.out.println("==============================");
        System.out.println("      DATA SAMPAH TERSIMPAN   ");
        System.out.println("==============================");
        System.out.printf("%-5s %-20s %-10s%n", "No.", "Jenis Sampah", "Berat");
        System.out.println("------------------------------------");
        
        int no = 1;
        for (String[] sampah : datasampah){
            System.out.printf("%-5d %-20s %-10s%n", no++, sampah[0], sampah[1]);
        }
        System.out.println();
    }
    
    private static void updatedatasampah(){
        if (datasampah.isEmpty()){
            System.out.println("Belum ada data sampah yang tersimpan.");
            System.out.println();
            return;
        }
        
        lihatdatasampah();
        System.out.print("Masukkan nomor data sampah yang ingin diupdate: ");
        int nomorUpdate = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        if (nomorUpdate >= 1 && nomorUpdate <= datasampah.size()){
            String[] sampah = datasampah.get(nomorUpdate - 1);
            System.out.printf("Data ditemukan: %s - %s%n", sampah[0], sampah[1]);
            
            System.out.print("Masukkan jenis sampah baru: ");
            String jenisBaru = scanner.nextLine();
            
            System.out.print("Masukkan berat sampah baru (Kg): ");
            String beratBaru = scanner.nextLine() + " Kg";
            
            sampah[0] = jenisBaru;
            sampah[1] = beratBaru;
            
            System.out.println("Data sampah berhasil diupdate!");
            System.out.println();
        } else {
            System.out.println("Nomor data tidak valid!");
            System.out.println();
        }
    }
    
    private static void hapusdatasampah(){
        if (datasampah.isEmpty()){
            System.out.println("Belum ada data sampah yang tersimpan.");
            System.out.println();
            return;
        }
        
        lihatdatasampah();
        System.out.print("Masukkan nomor data sampah yang ingin dihapus: ");
        int nomorHapus = scanner.nextInt();
        scanner.nextLine();
        
        if (nomorHapus >= 1 && nomorHapus <= datasampah.size()){
            String[] sampah = datasampah.get(nomorHapus - 1);
            System.out.printf("Data yang akan dihapus: %s - %s%n", sampah[0], sampah[1]);
            
            System.out.print("Apakah Anda yakin ingin menghapus? (y/n): ");
            String konfirmasi = scanner.nextLine();
            
            if (konfirmasi.equalsIgnoreCase("y") || konfirmasi.equalsIgnoreCase("yes")){
                datasampah.remove(nomorHapus - 1);
                System.out.println("Data sampah berhasil dihapus!");
            } else {
                System.out.println("Penghapusan dibatalkan.");
            }
            System.out.println();
        } else {
            System.out.println("Nomor data tidak valid!");
            System.out.println();
        }
    }
}