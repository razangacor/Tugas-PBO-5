/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package penilaiianmhs;

/**
 *
 * @author Vivobook
 */
public class penilaiian {
    String npm,nama,grade,keterangan;
    double nilaiKehadiran,nilaiTugas,nilaiUts,nilaiUas,nilaiAkhir,rataRata;
    
    public penilaiian(String nama,String npm,double nilaiKehadiran,double nilaiTugas,double nilaiUts, double nilaiUas){
        this.nama = nama;
        this.npm = npm;
        this.nilaiKehadiran = nilaiKehadiran;
        this.nilaiTugas = nilaiTugas;
        this.nilaiUts = nilaiUts;
        this.nilaiUas = nilaiUas;
        
        
        
    }
    
    public double hitungNilai(){
        nilaiAkhir = (10*nilaiKehadiran/100)+(20*nilaiTugas/100)+(30*nilaiUts/100)+(40*nilaiUas/100);
        return nilaiAkhir;
    }
    public double hitungRata(){
        rataRata = (nilaiKehadiran + nilaiTugas + nilaiUts + nilaiUas)/4;
        return rataRata;
    }
    
    public void hitungGrade(){
        if(nilaiAkhir <= 45){
            grade = "E";
            keterangan ="KURANG SEKALI";
        }else if(nilaiAkhir <=55){
            grade = "D";
            keterangan = "KURANG";
        }else if(nilaiAkhir <=55){
            grade = "C";
            keterangan = "CUKUP";
        }else if(nilaiAkhir <=55){
            grade = "B";
            keterangan = "BAIK";
        }else{
            grade = "A";
            keterangan = "ISTIMEWA";
        }
    }
    
    public void output(){
        System.out.println("Nama : "+nama);
        System.out.println("NPM : "+npm);
        System.out.println("Nilai Rata Rata : "+rataRata);
        System.out.println("Nilai Akhir : "+nilaiAkhir);
        System.out.println("Grade : "+grade);
        System.out.println("keterangan : "+keterangan);
    }
    
}
