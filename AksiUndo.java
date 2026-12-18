/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Uas_Asd;

/**
 *
 * @author rifgi
 */
public class AksiUndo {
    private String jenisAksi;
    private Produk dataProduk;
    private Pesanan dataPesanan;
    private Kurir dataKurir;

    public AksiUndo(String jenisAksi, Produk dataProduk, Pesanan dataPesanan, Kurir dataKurir) {
        this.jenisAksi = jenisAksi;
        this.dataProduk = dataProduk;
        this.dataPesanan = dataPesanan;
        this.dataKurir = dataKurir;
    }

    public String getJenisAksi() {
        return jenisAksi;
    }

    public Produk getDataProduk() {
        return dataProduk;
    }

    public Pesanan getDataPesanan() {
        return dataPesanan;
    }

    public Kurir getDataKurir() {
        return dataKurir;
    }

    public String getDeskripsiSingkat() {
        if ("TAMBAH_PRODUK".equals(jenisAksi) && dataProduk != null) {
            return "Tambah Produk (" + dataProduk.getKodeProduk() + ")";
        } else if ("TAMBAH_PESANAN".equals(jenisAksi) && dataPesanan != null) {
            return "Pesanan Baru (" + dataPesanan.getIdPesanan() + ")";
        } else if ("PROSES_KIRIM".equals(jenisAksi) && dataPesanan != null) {
            return "Kirim Pesanan (" + dataPesanan.getIdPesanan() + ")";
        }
        return jenisAksi;
    }
}