/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Uas_Asd;

/**
 *
 * @author rifgi
 */
public class CircularListKurir {

    private static class NodeKurir {
        Kurir data;
        NodeKurir next;

        NodeKurir(Kurir data) {
            this.data = data;
            this.next = null;
        }
    }

    private NodeKurir tail;
    private NodeKurir current;
    private int size;

    public CircularListKurir() {
        this.tail = null;
        this.current = null;
        this.size = 0;
    }

    public int getSize() {
        return size;
    }

    public void insert(Kurir kurir) {
        NodeKurir baru = new NodeKurir(kurir);
        if (tail == null) {
            tail = baru;
            tail.next = tail;
            current = tail;
        } else {
            baru.next = tail.next;
            tail.next = baru;
            tail = baru;
        }
        size++;
    }

    public boolean hapus(String idKurir) {
        if (tail == null) {
            return false;
        }

        NodeKurir prev = tail;
        NodeKurir curr = tail.next;

        for (int i = 0; i < size; i++) {
            if (curr.data.getIdKurir().equalsIgnoreCase(idKurir)) {
                if (size == 1) {
                    tail = null;
                    current = null;
                } else {
                    prev.next = curr.next;
                    if (curr == tail) {
                        tail = prev;
                    }
                    if (curr == current) {
                        current = curr.next;
                    }
                }
                size--;
                return true;
            }
            prev = curr;
            curr = curr.next;
        }
        return false;
    }

    public Kurir getKurirAktif() {
        if (current == null) {
            return null;
        }
        return current.data;
    }

    public void putarBerikutnya() {
        if (current != null) {
            current.data.tambahTotalAntar();
            current = current.next;
        }
    }

    public void kembalikanGiliranSebelumnya() {
        if (current == null || size == 0) {
            return;
        }
        NodeKurir temp = current;
        while (temp.next != current) {
            temp = temp.next;
        }
        current = temp;
        current.data.kurangiTotalAntar();
    }

    public Kurir[] getAll() {
        Kurir[] daftar = new Kurir[size];
        if (tail == null) {
            return daftar;
        }

        NodeKurir temp = tail.next;
        for (int i = 0; i < size; i++) {
            daftar[i] = temp.data;
            temp = temp.next;
        }
        return daftar;
    }
}
