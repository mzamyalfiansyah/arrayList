/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package menentukannilai;

import java.util.ArrayList;
/**
 *
 * @author elitebook
 */
public class Mahasiswa {

    private String nim;
    private String nama;
    private String alamat;
    private String mataKuliah;
    
    private double nilai1; 
    private double nilai2;
    private double nilaiUTS;
    private double nilai4; 
    private double nilai5;
    
    private double nilaiAkhir;
    
    public Mahasiswa(String nim, String nama, String alamat, String mataKuliah,
                     double nilai1, double nilai2, double nilaiUTS, double nilai4, double nilai5) {
        this.nim = nim;
        this.nama = nama;
        this.alamat = alamat;
        this.mataKuliah = mataKuliah;
        this.nilai1 = nilai1;
        this.nilai2 = nilai2;
        this.nilaiUTS = nilaiUTS;
        this.nilai4 = nilai4;
        this.nilai5 = nilai5;
        
        hitungNilaiAkhir();
    }
    
    private void hitungNilaiAkhir() {
        this.nilaiAkhir = 
            (nilai1 * 0.10) +
            (nilai2 * 0.15) +
            (nilaiUTS * 0.25) +
            (nilai4 * 0.15) +
            (nilai5 * 0.35);
    }
    
    public String getNim() { return nim; }
    public String getNama() { return nama; }
    public String getAlamat() { return alamat; }
    public String getMataKuliah() { return mataKuliah; }
    
    public double getNilaiAkhir() { return nilaiAkhir; }
    
    public Object[] toRowData() {
        String nilaiAkhirFormatted = String.format("%.2f", nilaiAkhir);

        return new Object[]{
            nim, 
            nama, 
            alamat, 
            mataKuliah, 
            nilaiAkhirFormatted
        };
    
    }
    
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        
    }
    
}
