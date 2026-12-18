/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Uas_Asd;

/**
 *
 * @author rifgi
 */
public class QueuePesanan {

    private Pesanan[] data;
    private int front;
    private int rear;
    private int size;
    private int kapasitas;

    public QueuePesanan(int kapasitas) {
        this.kapasitas = kapasitas;
        this.data = new Pesanan[kapasitas];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == kapasitas;
    }

    public int getSize() {
        return size;
    }

    public boolean enqueue(Pesanan pesanan) {
        if (isFull()) {
            return false;
        }
        rear = (rear + 1) % kapasitas;
        data[rear] = pesanan;
        size++;
        return true;
    }

    public Pesanan dequeue() {
        if (isEmpty()) {
            return null;
        }
        Pesanan pesananDepan = data[front];
        data[front] = null;
        front = (front + 1) % kapasitas;
        size--;
        return pesananDepan;
    }

    public boolean enqueueDepan(Pesanan pesanan) {
        if (isFull()) {
            return false;
        }
        front = (front - 1 + kapasitas) % kapasitas;
        data[front] = pesanan;
        size++;
        return true;
    }

    public boolean hapusById(String idPesanan) {
        if (isEmpty()) {
            return false;
        }
        Pesanan[] sementara = new Pesanan[kapasitas];
        int indeksBaru = 0;
        boolean ditemukan = false;

        for (int i = 0; i < size; i++) {
            int idx = (front + i) % kapasitas;
            if (!ditemukan && data[idx].getIdPesanan().equalsIgnoreCase(idPesanan)) {
                ditemukan = true;
            } else {
                sementara[indeksBaru++] = data[idx];
            }
        }

        if (ditemukan) {
            data = sementara;
            front = 0;
            size = indeksBaru;
            rear = (size == 0) ? -1 : size - 1;
        }
        return ditemukan;
    }

    public void clear() {
        for (int i = 0; i < kapasitas; i++) {
            data[i] = null;
        }
        front = 0;
        rear = -1;
        size = 0;
    }

    public String print() {
        if (isEmpty()) {
            return "Antrean pesanan kosong.";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < size; i++) {
            int idx = (front + i) % kapasitas;
            sb.append("[").append(i + 1).append("] ").append(data[idx].toString()).append("\n");
        }
        return sb.toString();
    }

    public Pesanan[] getAll() {
        Pesanan[] daftar = new Pesanan[size];
        for (int i = 0; i < size; i++) {
            int idx = (front + i) % kapasitas;
            daftar[i] = data[idx];
        }
        return daftar;
    }
}
