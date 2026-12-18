/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Uas_Asd;

/**
 *
 * @author rifgi
 */
public class Kurir {
    private String idKurir;
    private String nama;
    private String platNomor;
    private int totalAntar;

    public Kurir(String idKurir, String nama, String platNomor) {
        this.idKurir = idKurir;
        this.nama = nama;
        this.platNomor = platNomor;
        this.totalAntar = 0;
    }

    public String getIdKurir() {
        return idKurir;
    }

    public String getNama() {
        return nama;
    }

    public String getPlatNomor() {
        return platNomor;
    }

    public int getTotalAntar() {
        return totalAntar;
    }

    public void tambahTotalAntar() {
        this.totalAntar++;
    }

    public void kurangiTotalAntar() {
        if (this.totalAntar > 0) {
            this.totalAntar--;
        }
    }

    @Override
    public String toString() {
        return idKurir + " - " + nama + " (" + platNomor + ")";
    }
}