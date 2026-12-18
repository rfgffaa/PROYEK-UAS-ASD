/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Uas_Asd;

/**
 *
 * @author rifgi
 */
public class Pesanan {
    private String idPesanan;
    private String namaPelanggan;
    private String kodeProduk;
    private int jumlah;
    private double totalHarga;
    private String lokasiTujuan;
    private String status;
    private String infoKurir;

    public Pesanan(String idPesanan, String namaPelanggan, String kodeProduk, int jumlah, double totalHarga, String lokasiTujuan) {
        this.idPesanan = idPesanan;
        this.namaPelanggan = namaPelanggan;
        this.kodeProduk = kodeProduk;
        this.jumlah = jumlah;
        this.totalHarga = totalHarga;
        this.lokasiTujuan = lokasiTujuan;
        this.status = "Menunggu";
        this.infoKurir = "-";
    }

    public String getIdPesanan() {
        return idPesanan;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public String getKodeProduk() {
        return kodeProduk;
    }

    public int getJumlah() {
        return jumlah;
    }

    public double getTotalHarga() {
        return totalHarga;
    }

    public String getLokasiTujuan() {
        return lokasiTujuan;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getInfoKurir() {
        return infoKurir;
    }

    public void setInfoKurir(String infoKurir) {
        this.infoKurir = infoKurir;
    }

    @Override
    public String toString() {
        return idPesanan + " | " + namaPelanggan + " | " + kodeProduk + " (" + jumlah + "x) | Tujuan: " + lokasiTujuan + " | " + status;
    }
}