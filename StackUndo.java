/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Uas_Asd;

/**
 *
 * @author rifgi
 */
public class StackUndo {
    private AksiUndo[] data;
    private int top;
    private int kapasitas;

    public StackUndo(int kapasitas) {
        this.kapasitas = kapasitas;
        this.data = new AksiUndo[kapasitas];
        this.top = -1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == kapasitas - 1;
    }

    public boolean push(AksiUndo aksi) {
        if (isFull()) {
            // Geser elemen lama ke bawah agar aksi terbaru tetap masuk
            for (int i = 0; i < kapasitas - 1; i++) {
                data[i] = data[i + 1];
            }
            data[top] = aksi;
            return true;
        }
        data[++top] = aksi;
        return true;
    }

    public AksiUndo pop() {
        if (isEmpty()) {
            return null;
        }
        AksiUndo aksiTeratas = data[top];
        data[top] = null;
        top--;
        return aksiTeratas;
    }

    public AksiUndo peek() {
        if (isEmpty()) {
            return null;
        }
        return data[top];
    }

    public void clear() {
        for (int i = 0; i <= top; i++) {
            data[i] = null;
        }
        top = -1;
    }
}