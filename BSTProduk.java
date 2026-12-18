/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Uas_Asd;

import java.util.ArrayList;

/**
 *
 * @author rifgi
 */

public class BSTProduk {

    public static class NodeBST {

        public Produk data;
        public NodeBST left;
        public NodeBST right;

        public NodeBST(Produk data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    private NodeBST root;

    public BSTProduk() {
        this.root = null;
    }

    public NodeBST getRoot() {
        return root;
    }

    public void insert(Produk produk) {
        root = insertRekursif(root, produk);
    }

    private NodeBST insertRekursif(NodeBST current, Produk produk) {
        if (current == null) {
            return new NodeBST(produk);
        }

        int banding = produk.getKodeProduk().compareToIgnoreCase(current.data.getKodeProduk());
        if (banding < 0) {
            current.left = insertRekursif(current.left, produk);
        } else if (banding > 0) {
            current.right = insertRekursif(current.right, produk);
        }
        return current;
    }

    public Produk search(String kodeProduk) {
        return searchRekursif(root, kodeProduk);
    }

    private Produk searchRekursif(NodeBST current, String kodeProduk) {
        if (current == null) {
            return null;
        }

        int banding = kodeProduk.compareToIgnoreCase(current.data.getKodeProduk());
        if (banding == 0) {
            return current.data;
        } else if (banding < 0) {
            return searchRekursif(current.left, kodeProduk);
        } else {
            return searchRekursif(current.right, kodeProduk);
        }
    }

    public Produk findMin() {
        if (root == null) {
            return null;
        }
        NodeBST current = root;
        while (current.left != null) {
            current = current.left;
        }
        return current.data;
    }

    public Produk findMax() {
        if (root == null) {
            return null;
        }
        NodeBST current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.data;
    }

    public void hapus(String kodeProduk) {
        root = hapusRekursif(root, kodeProduk);
    }

    private NodeBST hapusRekursif(NodeBST current, String kodeProduk) {
        if (current == null) {
            return null;
        }

        int banding = kodeProduk.compareToIgnoreCase(current.data.getKodeProduk());
        if (banding < 0) {
            current.left = hapusRekursif(current.left, kodeProduk);
        } else if (banding > 0) {
            current.right = hapusRekursif(current.right, kodeProduk);
        } else {
            if (current.left == null) {
                return current.right;
            }
            if (current.right == null) {
                return current.left;
            }

            NodeBST terkecilKanan = cariNodeTerkecil(current.right);
            current.data = terkecilKanan.data;
            current.right = hapusRekursif(current.right, terkecilKanan.data.getKodeProduk());
        }
        return current;
    }

    private NodeBST cariNodeTerkecil(NodeBST node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    public Produk[] inorder() {
        ArrayList<Produk> hasil = new ArrayList<>();
        inorderRekursif(root, hasil);
        return hasil.toArray(new Produk[0]);
    }

    private void inorderRekursif(NodeBST node, ArrayList<Produk> hasil) {
        if (node != null) {
            inorderRekursif(node.left, hasil);
            hasil.add(node.data);
            inorderRekursif(node.right, hasil);
        }
    }

    public Produk[] preorder() {
        ArrayList<Produk> hasil = new ArrayList<>();
        preorderRekursif(root, hasil);
        return hasil.toArray(new Produk[0]);
    }

    private void preorderRekursif(NodeBST node, ArrayList<Produk> hasil) {
        if (node != null) {
            hasil.add(node.data);
            preorderRekursif(node.left, hasil);
            preorderRekursif(node.right, hasil);
        }
    }

    public Produk[] postorder() {
        ArrayList<Produk> hasil = new ArrayList<>();
        postorderRekursif(root, hasil);
        return hasil.toArray(new Produk[0]);
    }

    private void postorderRekursif(NodeBST node, ArrayList<Produk> hasil) {
        if (node != null) {
            postorderRekursif(node.left, hasil);
            postorderRekursif(node.right, hasil);
            hasil.add(node.data);
        }
    }
}
