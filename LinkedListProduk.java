/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Uas_Asd;

/**
 *
 * @author rifgi
 */
public class LinkedListProduk {

    public static class NodeProduk {
        public Produk data;
        public NodeProduk next;

        public NodeProduk(Produk data) {
            this.data = data;
            this.next = null;
        }
    }

    private NodeProduk head;
    private int size;

    public LinkedListProduk() {
        this.head = null;
        this.size = 0;
    }

    public NodeProduk getHead() {
        return head;
    }

    public int getSize() {
        return size;
    }

    public void insertDepan(Produk produk) {
        NodeProduk baru = new NodeProduk(produk);
        baru.next = head;
        head = baru;
        size++;
    }

    public void insertBelakang(Produk produk) {
        NodeProduk baru = new NodeProduk(produk);
        if (head == null) {
            head = baru;
        } else {
            NodeProduk current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = baru;
        }
        size++;
    }

    public boolean hapus(String kodeProduk) {
        if (head == null) {
            return false;
        }

        if (head.data.getKodeProduk().equalsIgnoreCase(kodeProduk)) {
            head = head.next;
            size--;
            return true;
        }

        NodeProduk current = head;
        while (current.next != null && !current.next.data.getKodeProduk().equalsIgnoreCase(kodeProduk)) {
            current = current.next;
        }

        if (current.next != null) {
            current.next = current.next.next;
            size--;
            return true;
        }
        return false;
    }

    public Produk cariByKode(String kodeProduk) {
        NodeProduk current = head;
        while (current != null) {
            if (current.data.getKodeProduk().equalsIgnoreCase(kodeProduk)) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    public Produk[] cariByNama(String kataKunci) {
        int hitung = 0;
        NodeProduk current = head;
        while (current != null) {
            if (current.data.getNama().toLowerCase().contains(kataKunci.toLowerCase())) {
                hitung++;
            }
            current = current.next;
        }

        Produk[] hasil = new Produk[hitung];
        int indeks = 0;
        current = head;
        while (current != null) {
            if (current.data.getNama().toLowerCase().contains(kataKunci.toLowerCase())) {
                hasil[indeks++] = current.data;
            }
            current = current.next;
        }
        return hasil;
    }

    public Produk[] getAll() {
        Produk[] daftar = new Produk[size];
        NodeProduk current = head;
        int indeks = 0;
        while (current != null) {
            daftar[indeks++] = current.data;
            current = current.next;
        }
        return daftar;
    }
}
