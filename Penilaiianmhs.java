/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package penilaiianmhs;
import java.util.Scanner;
/**
 *
 * @author Vivobook
 */
public class Penilaiianmhs {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan Nama Anda : ");
        String nama = input.nextLine();
        System.out.print("Masukkan NPM Anda : ");
        String npm = input.nextLine();
        System.out.print("Masukkan Nilai Kehadiran Anda : ");
        double absen = input.nextDouble();
        System.out.print("Masukkan Nilai Tugas Anda : ");
        double tugas = input.nextDouble();
        System.out.print("Masukkan Nilai UTS Anda : ");
        double uts = input.nextDouble();
        System.out.print("Masukkan Nilai UAS Anda : ");
        double uas = input.nextDouble();
        
        penilaiian hitung = new penilaiian(nama,npm,absen,tugas,uts,uas);
        hitung.hitungNilai();
        hitung.hitungRata();
        hitung.hitungGrade();
        hitung.output();
        
        
        
        
    }
    
}
