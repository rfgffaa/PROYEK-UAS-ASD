/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Uas_Asd;

/**
 *
 * @author rifgi
 */
public class DataInisial {

    public static void muatProduk(LinkedListProduk listProduk, BSTProduk bstProduk) {
        Produk[] daftar = {
            new Produk("MAKANAN-001", "Keripik Singkong Balado", "Makanan", 15000, 25),
            new Produk("MAKANAN-002", "Amplang Ikan Tenggiri", "Makanan", 25000, 18),
            new Produk("MAKANAN-003", "Kue Lapis Legit Mini", "Makanan", 30000, 12),
            new Produk("MAKANAN-004", "Kerupuk Ikan Haruan", "Makanan", 20000, 22),
            new Produk("MAKANAN-005", "Brownies Panggang Coklat", "Makanan", 35000, 15),
            new Produk("MAKANAN-006", "Pisang Sale Krispi", "Makanan", 18000, 20),
            new Produk("MAKANAN-007", "Kacang Bawang Gurih", "Makanan", 14000, 30),
            new Produk("MAKANAN-008", "Abon Ikan Gabus", "Makanan", 28000, 16),
            new Produk("MAKANAN-009", "Donat Kentang Isi 6", "Makanan", 24000, 14),
            new Produk("MAKANAN-010", "Stik Keju Renyah", "Makanan", 16000, 28),
            new Produk("MINUMAN-001", "Es Kopi Susu Gula Aren", "Minuman", 15000, 30),
            new Produk("MINUMAN-002", "Teh Tarik Botol 250ml", "Minuman", 12000, 35),
            new Produk("MINUMAN-003", "Jus Mangga Segar", "Minuman", 14000, 20),
            new Produk("MINUMAN-004", "Susu Kurma Madu", "Minuman", 18000, 24),
            new Produk("MINUMAN-005", "Jahe Merah Instan", "Minuman", 22000, 18),
            new Produk("MINUMAN-006", "Es Coklat Klasik", "Minuman", 13000, 26),
            new Produk("MINUMAN-007", "Lemon Tea Segar", "Minuman", 10000, 40),
            new Produk("MINUMAN-008", "Matcha Latte Botol", "Minuman", 17000, 22),
            new Produk("MINUMAN-009", "Sirup Markisa Lokal", "Minuman", 27000, 15),
            new Produk("MINUMAN-010", "Wedang Uwuh Kemasan", "Minuman", 19000, 20)
        };

        for (Produk p : daftar) {
            listProduk.insertBelakang(p);
        }

        int[] urutanBST = {9, 4, 14, 1, 6, 11, 17, 0, 2, 3, 5, 7, 8, 10, 12, 13, 15, 16, 18, 19};
        for (int idx : urutanBST) {
            bstProduk.insert(daftar[idx]);
        }
    }

    public static void muatKurir(CircularListKurir listKurir) {
        listKurir.insert(new Kurir("GOJEK-01", "Budi Santoso", "DA 1234 AB"));
        listKurir.insert(new Kurir("GOJEK-02", "Rizky Pratama", "DA 5678 CD"));
        listKurir.insert(new Kurir("GOJEK-03", "Hendra Wijaya", "DA 9012 EF"));
        listKurir.insert(new Kurir("GOJEK-04", "Dedi Kurniawan", "DA 3456 GH"));
    }

    public static void muatGraf(GrafRute graf) {
        String[] lokasi = {
            "Gudang_UMKM",
            "Pasar_Sentral",
            "Jl_Merdeka",
            "Komplek_Griya",
            "Kawasan_Kampus",
            "Perumahan_Asri",
            "Taman_Kota",
            "Kelurahan_Baru"
        };

        for (String loc : lokasi) {
            graf.tambahSimpul(loc);
        }

        graf.tambahSisi("Gudang_UMKM", "Jl_Merdeka", 2);
        graf.tambahSisi("Gudang_UMKM", "Pasar_Sentral", 4);
        graf.tambahSisi("Gudang_UMKM", "Komplek_Griya", 5);
        graf.tambahSisi("Jl_Merdeka", "Kawasan_Kampus", 3);
        graf.tambahSisi("Jl_Merdeka", "Taman_Kota", 4);
        graf.tambahSisi("Pasar_Sentral", "Taman_Kota", 2);
        graf.tambahSisi("Pasar_Sentral", "Perumahan_Asri", 6);
        graf.tambahSisi("Komplek_Griya", "Kawasan_Kampus", 2);
        graf.tambahSisi("Komplek_Griya", "Kelurahan_Baru", 4);
        graf.tambahSisi("Kawasan_Kampus", "Kelurahan_Baru", 3);
        graf.tambahSisi("Taman_Kota", "Perumahan_Asri", 3);
        graf.tambahSisi("Perumahan_Asri", "Kelurahan_Baru", 2);
    }
}
