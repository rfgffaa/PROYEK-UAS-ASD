/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Uas_Asd;

/**
 *
 * @author rifgi
 */
public class RekursiHelper {

    public static int hitungTotalStok(LinkedListProduk.NodeProduk node) {
        if (node == null) {
            return 0;
        }
        return node.data.getStok() + hitungTotalStok(node.next);
    }

    public static double hitungTotalNilaiAset(LinkedListProduk.NodeProduk node) {
        if (node == null) {
            return 0;
        }
        double nilaiNodeIni = node.data.getHarga() * node.data.getStok();
        return nilaiNodeIni + hitungTotalNilaiAset(node.next);
    }

    public static int hitungStokPerKategori(BSTProduk.NodeBST node, String kategori) {
        if (node == null) {
            return 0;
        }
        int stokIni = node.data.getKategori().equalsIgnoreCase(kategori) ? node.data.getStok() : 0;
        return stokIni
                + hitungStokPerKategori(node.left, kategori)
                + hitungStokPerKategori(node.right, kategori);
    }
}