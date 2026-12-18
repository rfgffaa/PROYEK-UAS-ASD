/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Uas_Asd;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.PriorityQueue;

/**
 *
 * @author rifgi
 */

public class GrafRute {

    public static class Sisi {

        public int tujuan;
        public int jarak;

        public Sisi(int tujuan, int jarak) {
            this.tujuan = tujuan;
            this.jarak = jarak;
        }
    }

    private ArrayList<String> daftarSimpul;
    private ArrayList<ArrayList<Sisi>> adjList;

    public GrafRute() {
        this.daftarSimpul = new ArrayList<>();
        this.adjList = new ArrayList<>();
    }

    public void tambahSimpul(String namaLokasi) {
        if (!daftarSimpul.contains(namaLokasi)) {
            daftarSimpul.add(namaLokasi);
            adjList.add(new ArrayList<>());
        }
    }

    public void tambahSisi(String asal, String tujuan, int jarak) {
        int idxAsal = daftarSimpul.indexOf(asal);
        int idxTujuan = daftarSimpul.indexOf(tujuan);
        if (idxAsal == -1 || idxTujuan == -1) {
            return;
        }
        adjList.get(idxAsal).add(new Sisi(idxTujuan, jarak));
        adjList.get(idxTujuan).add(new Sisi(idxAsal, jarak));
    }

    public String[] getDaftarSimpul() {
        return daftarSimpul.toArray(new String[0]);
    }

    public String getDaftarKoneksi() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < daftarSimpul.size(); i++) {
            for (Sisi s : adjList.get(i)) {
                if (i < s.tujuan) {
                    sb.append("- ")
                            .append(daftarSimpul.get(i))
                            .append(" <--> ")
                            .append(daftarSimpul.get(s.tujuan))
                            .append(" (")
                            .append(s.jarak)
                            .append(" km)\n");
                }
            }
        }
        return sb.toString();
    }

    public String bfs(String titikMulai) {
        int start = daftarSimpul.indexOf(titikMulai);
        if (start == -1) {
            return "Lokasi awal tidak ditemukan.";
        }

        boolean[] dikunjungi = new boolean[daftarSimpul.size()];
        ArrayList<Integer> antrean = new ArrayList<>();
        ArrayList<String> urutan = new ArrayList<>();

        dikunjungi[start] = true;
        antrean.add(start);

        int headIdx = 0;
        while (headIdx < antrean.size()) {
            int curr = antrean.get(headIdx++);
            urutan.add(daftarSimpul.get(curr));

            for (Sisi s : adjList.get(curr)) {
                if (!dikunjungi[s.tujuan]) {
                    dikunjungi[s.tujuan] = true;
                    antrean.add(s.tujuan);
                }
            }
        }

        String status = (urutan.size() == daftarSimpul.size())
                ? "Semua lokasi terhubung."
                : "Peringatan: Ada lokasi yang belum terhubung.";

        return "Urutan Jangkauan (BFS) dari " + titikMulai + ":\n"
                + String.join(" -> ", urutan)
                + "\nStatus: " + status;
    }

    public String dijkstra(String asal, String tujuan) {
        int start = daftarSimpul.indexOf(asal);
        int end = daftarSimpul.indexOf(tujuan);

        if (start == -1 || end == -1) {
            return "Lokasi asal atau tujuan tidak ditemukan.";
        }

        int n = daftarSimpul.size();
        int[] jarak = new int[n];
        int[] prev = new int[n];
        Arrays.fill(jarak, Integer.MAX_VALUE);
        Arrays.fill(prev, -1);

        jarak[start] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.add(new int[]{start, 0});

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int u = curr[0];
            int distU = curr[1];

            if (distU > jarak[u]) {
                continue;
            }

            for (Sisi s : adjList.get(u)) {
                int v = s.tujuan;
                int jarakBaru = distU + s.jarak;
                if (jarakBaru < jarak[v]) {
                    jarak[v] = jarakBaru;
                    prev[v] = u;
                    pq.add(new int[]{v, jarakBaru});
                }
            }
        }

        if (jarak[end] == Integer.MAX_VALUE) {
            return "Tidak ada rute yang menghubungkan " + asal + " ke " + tujuan + ".";
        }

        ArrayList<String> jalur = new ArrayList<>();
        for (int at = end; at != -1; at = prev[at]) {
            jalur.add(daftarSimpul.get(at));
        }
        Collections.reverse(jalur);

        return "Rute Tercepat (Dijkstra):\n"
                + String.join(" ---> ", jalur)
                + "\nTotal Jarak Tempuh: " + jarak[end] + " km";
    }
}
