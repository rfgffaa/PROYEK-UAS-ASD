/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Uas_Asd;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author rifgi
 */
public class MainFrame extends JFrame {

    private final Color WARNA_HIJAU_TUA = new Color(27, 94, 32);
    private final Color WARNA_HIJAU_TOMBOL = new Color(46, 125, 50);
    private final Color WARNA_HIJAU_MUDA = new Color(232, 245, 233);
    private final Color WARNA_BIRU_TOMBOL = new Color(25, 118, 210);
    private final Color WARNA_MERAH_TOMBOL = new Color(198, 40, 40);
    private final Color WARNA_ORANYE_TOMBOL = new Color(230, 81, 0);
    private final Color WARNA_LATAR = new Color(244, 246, 249);
    private final Color WARNA_BORDER = new Color(218, 224, 230);

    private LinkedListProduk listProduk;
    private BSTProduk bstProduk;
    private CircularListKurir listKurir;
    private QueuePesanan queuePesanan;
    private StackUndo stackUndo;
    private GrafRute grafRute;

    private int counterMakanan = 10;
    private int counterMinuman = 10;
    private int counterPesanan = 0;

    private JComboBox<String> cbKategori;
    private JLabel lblKodeOtomatis;
    private JTextField tfNamaProduk, tfHargaProduk, tfStokProduk;
    private JTextField tfCariKode, tfCariNama;
    private DefaultTableModel modelTabelProduk;
    private JTable tabelProduk;

    private JTextField tfNamaPelanggan, tfJumlahBeli;
    private JComboBox<String> cbPilihProduk, cbLokasiTujuan;
    private JLabel lblKurirAktif, lblTotalAntarKurir, lblUndoPeek;
    private JTextArea taAntrean;

    private JComboBox<String> cbRuteTujuan;
    private JTextArea taHasilRute;

    private JLabel lblValTotalStok, lblValTotalAset, lblValStokMakanan, lblValStokMinuman;
    private JLabel lblStatusBar;

    private final NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"));

    public MainFrame() {
        inisialisasiStrukturData();
        inisialisasiUI();
        muatSemuaTampilan();
    }

    private void inisialisasiStrukturData() {
        listProduk = new LinkedListProduk();
        bstProduk = new BSTProduk();
        listKurir = new CircularListKurir();
        queuePesanan = new QueuePesanan(30);
        stackUndo = new StackUndo(20);
        grafRute = new GrafRute();

        DataInisial.muatProduk(listProduk, bstProduk);
        DataInisial.muatKurir(listKurir);
        DataInisial.muatGraf(grafRute);
    }

    private void inisialisasiUI() {
        setTitle("KurirUMKM - Sistem Gudang & Pengiriman Mitra Gojek");
        setSize(1040, 680);
        setMinimumSize(new Dimension(920, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(WARNA_LATAR);

        add(buatHeaderBanner(), BorderLayout.NORTH);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("SansSerif", Font.BOLD, 13));
        tabbedPane.setBackground(Color.WHITE);
        tabbedPane.addTab("1. Katalog Produk (Linked List & BST)", buatTabKatalog());
        tabbedPane.addTab("2. Antrean & Kurir Gojek (Queue, Circular, Stack)", buatTabAntrean());
        tabbedPane.addTab("3. Rute Pengiriman (Graf & Dijkstra)", buatTabRute());
        tabbedPane.addTab("4. Rekap Gudang (Rekursi)", buatTabRekap());

        JPanel panelTengah = new JPanel(new BorderLayout());
        panelTengah.setBackground(WARNA_LATAR);
        panelTengah.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        panelTengah.add(tabbedPane, BorderLayout.CENTER);
        add(panelTengah, BorderLayout.CENTER);

        add(buatStatusBar(), BorderLayout.SOUTH);
    }

    private JPanel buatHeaderBanner() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(WARNA_HIJAU_TUA);
        header.setBorder(BorderFactory.createEmptyBorder(14, 18, 14, 18));

        JPanel kiri = new JPanel(new GridLayout(2, 1, 0, 2));
        kiri.setOpaque(false);

        JLabel judul = new JLabel("KURIR UMKM x GOJEK");
        judul.setFont(new Font("SansSerif", Font.BOLD, 20));
        judul.setForeground(Color.WHITE);

        JLabel subjudul = new JLabel("Sistem Manajemen Gudang & Pengiriman UMKM Lokal");
        subjudul.setFont(new Font("SansSerif", Font.PLAIN, 12));
        subjudul.setForeground(new Color(220, 237, 200));

        kiri.add(judul);
        kiri.add(subjudul);

        JLabel badge = new JLabel("  Mode: GUI  |  Pengguna: Admin Gudang  ");
        badge.setFont(new Font("SansSerif", Font.BOLD, 12));
        badge.setForeground(Color.WHITE);
        badge.setOpaque(true);
        badge.setBackground(new Color(56, 142, 60));
        badge.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));

        JPanel kanan = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 6));
        kanan.setOpaque(false);
        kanan.add(badge);

        header.add(kiri, BorderLayout.WEST);
        header.add(kanan, BorderLayout.EAST);
        return header;
    }

    private JPanel buatStatusBar() {
        JPanel statusBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 6));
        statusBar.setBackground(Color.WHITE);
        statusBar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, WARNA_BORDER));

        lblStatusBar = new JLabel();
        lblStatusBar.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblStatusBar.setForeground(new Color(66, 66, 66));
        statusBar.add(lblStatusBar);
        return statusBar;
    }

    private JPanel buatCardPanel(String judul) {
        JPanel card = new JPanel(new BorderLayout(8, 8));
        card.setBackground(Color.WHITE);
        Border garisLuar = BorderFactory.createLineBorder(WARNA_BORDER, 1);
        Border jarakDalam = BorderFactory.createEmptyBorder(10, 12, 10, 12);
        card.setBorder(BorderFactory.createCompoundBorder(garisLuar, jarakDalam));

        if (judul != null && !judul.isEmpty()) {
            JLabel lblJudul = new JLabel(judul);
            lblJudul.setFont(new Font("SansSerif", Font.BOLD, 13));
            lblJudul.setForeground(new Color(33, 33, 33));
            lblJudul.setBorder(BorderFactory.createEmptyBorder(0, 0, 4, 0));
            card.add(lblJudul, BorderLayout.NORTH);
        }
        return card;
    }

    private JButton buatTombol(String teks, Color warnaLatar) {
        JButton btn = new JButton(teks);
        btn.setBackground(warnaLatar);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private JPanel buatTabKatalog() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(WARNA_LATAR);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel panelAtas = new JPanel(new GridLayout(2, 1, 0, 10));
        panelAtas.setOpaque(false);

        JPanel cardTambah = buatCardPanel("Tambah / Hapus Produk Baru (Linked List & BST)");
        JPanel isiTambah = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        isiTambah.setOpaque(false);

        cbKategori = new JComboBox<>(new String[]{"Makanan", "Minuman"});
        cbKategori.addActionListener(e -> perbaruiLabelKodeOtomatis());

        lblKodeOtomatis = new JLabel();
        lblKodeOtomatis.setFont(new Font("SansSerif", Font.BOLD, 12));
        lblKodeOtomatis.setForeground(WARNA_HIJAU_TUA);
        lblKodeOtomatis.setOpaque(true);
        lblKodeOtomatis.setBackground(WARNA_HIJAU_MUDA);
        lblKodeOtomatis.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));

        tfNamaProduk = new JTextField(14);
        tfHargaProduk = new JTextField(7);
        tfStokProduk = new JTextField(4);

        JButton btnTambahDepan = buatTombol("+ Tambah Depan", WARNA_HIJAU_TOMBOL);
        JButton btnTambahBelakang = buatTombol("+ Tambah Belakang", WARNA_HIJAU_TOMBOL);
        JButton btnHapusProduk = buatTombol("Hapus Terpilih", WARNA_MERAH_TOMBOL);

        btnTambahDepan.addActionListener(e -> tambahProduk(true));
        btnTambahBelakang.addActionListener(e -> tambahProduk(false));
        btnHapusProduk.addActionListener(e -> hapusProdukTerpilih());

        isiTambah.add(new JLabel("Kategori:"));
        isiTambah.add(cbKategori);
        isiTambah.add(lblKodeOtomatis);
        isiTambah.add(new JLabel("Nama:"));
        isiTambah.add(tfNamaProduk);
        isiTambah.add(new JLabel("Harga:"));
        isiTambah.add(tfHargaProduk);
        isiTambah.add(new JLabel("Stok:"));
        isiTambah.add(tfStokProduk);
        isiTambah.add(btnTambahDepan);
        isiTambah.add(btnTambahBelakang);
        isiTambah.add(btnHapusProduk);
        cardTambah.add(isiTambah, BorderLayout.CENTER);

        JPanel cardCari = buatCardPanel("Pencarian & Traversal BST (Binary Search Tree)");
        JPanel isiCari = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        isiCari.setOpaque(false);

        tfCariKode = new JTextField(10);
        JButton btnCariKode = buatTombol("Cari BST", WARNA_HIJAU_TOMBOL);
        tfCariNama = new JTextField(10);
        JButton btnCariNama = buatTombol("Cari List", WARNA_HIJAU_TOMBOL);

        JButton btnInorder = buatTombol("Urut Kode (Inorder)", WARNA_BIRU_TOMBOL);
        JButton btnPreorder = buatTombol("Preorder", WARNA_BIRU_TOMBOL);
        JButton btnPostorder = buatTombol("Postorder", WARNA_BIRU_TOMBOL);
        JButton btnMinMax = buatTombol("Min / Max", WARNA_BIRU_TOMBOL);
        JButton btnReset = buatTombol("Reset Tabel", new Color(96, 125, 139));

        btnCariKode.addActionListener(e -> cariProdukBST());
        btnCariNama.addActionListener(e -> cariProdukList());
        btnInorder.addActionListener(e -> tampilkanProdukDiTabel(bstProduk.inorder()));
        btnPreorder.addActionListener(e -> tampilkanProdukDiTabel(bstProduk.preorder()));
        btnPostorder.addActionListener(e -> tampilkanProdukDiTabel(bstProduk.postorder()));
        btnMinMax.addActionListener(e -> tampilkanMinMaxBST());
        btnReset.addActionListener(e -> tampilkanProdukDiTabel(listProduk.getAll()));

        isiCari.add(new JLabel("Kode:"));
        isiCari.add(tfCariKode);
        isiCari.add(btnCariKode);
        isiCari.add(new JLabel("Nama:"));
        isiCari.add(tfCariNama);
        isiCari.add(btnCariNama);
        isiCari.add(btnInorder);
        isiCari.add(btnPreorder);
        isiCari.add(btnPostorder);
        isiCari.add(btnMinMax);
        isiCari.add(btnReset);
        cardCari.add(isiCari, BorderLayout.CENTER);

        panelAtas.add(cardTambah);
        panelAtas.add(cardCari);

        JPanel cardTabel = buatCardPanel("Daftar Produk UMKM");
        String[] kolom = {"Kode Produk", "Nama Produk", "Kategori", "Harga (Rp)", "Stok"};
        modelTabelProduk = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelProduk = new JTable(modelTabelProduk);
        tabelProduk.setRowHeight(28);
        tabelProduk.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tabelProduk.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        tabelProduk.setShowGrid(true);
        tabelProduk.setGridColor(new Color(230, 234, 238));
        tabelProduk.setSelectionBackground(WARNA_HIJAU_MUDA);
        tabelProduk.setSelectionForeground(Color.BLACK);

        cardTabel.add(new JScrollPane(tabelProduk), BorderLayout.CENTER);

        panel.add(panelAtas, BorderLayout.NORTH);
        panel.add(cardTabel, BorderLayout.CENTER);
        return panel;
    }

    private JPanel buatTabAntrean() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(WARNA_LATAR);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel panelAtas = new JPanel(new GridLayout(1, 2, 12, 0));
        panelAtas.setOpaque(false);

        JPanel cardPesanan = buatCardPanel("Buat Pesanan Baru (Queue Enqueue)");
        JPanel formPesanan = new JPanel(new GridLayout(5, 2, 8, 8));
        formPesanan.setOpaque(false);

        tfNamaPelanggan = new JTextField();
        cbPilihProduk = new JComboBox<>();
        tfJumlahBeli = new JTextField("1");
        cbLokasiTujuan = new JComboBox<>();

        JButton btnMasukAntrean = buatTombol("+ Masuk Antrean Pesanan", WARNA_HIJAU_TOMBOL);
        btnMasukAntrean.addActionListener(e -> tambahPesananBaru());

        formPesanan.add(new JLabel("Nama Pemesan:"));
        formPesanan.add(tfNamaPelanggan);
        formPesanan.add(new JLabel("Kode Produk:"));
        formPesanan.add(cbPilihProduk);
        formPesanan.add(new JLabel("Jumlah Beli:"));
        formPesanan.add(tfJumlahBeli);
        formPesanan.add(new JLabel("Lokasi Tujuan:"));
        formPesanan.add(cbLokasiTujuan);
        formPesanan.add(new JLabel(""));
        formPesanan.add(btnMasukAntrean);
        cardPesanan.add(formPesanan, BorderLayout.CENTER);

        JPanel cardKurir = new JPanel(new BorderLayout(8, 8));
        cardKurir.setBackground(WARNA_HIJAU_MUDA);
        cardKurir.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(WARNA_HIJAU_TOMBOL, 1),
                BorderFactory.createEmptyBorder(10, 14, 10, 14)));

        JLabel judulKurir = new JLabel("Giliran Kurir Gojek Aktif (Circular Linked List)");
        judulKurir.setFont(new Font("SansSerif", Font.BOLD, 13));
        judulKurir.setForeground(WARNA_HIJAU_TUA);
        cardKurir.add(judulKurir, BorderLayout.NORTH);

        JPanel isiKurir = new JPanel(new GridLayout(4, 1, 6, 8));
        isiKurir.setOpaque(false);

        lblKurirAktif = new JLabel();
        lblKurirAktif.setFont(new Font("SansSerif", Font.BOLD, 15));
        lblKurirAktif.setForeground(new Color(27, 94, 32));

        lblTotalAntarKurir = new JLabel();
        lblTotalAntarKurir.setFont(new Font("SansSerif", Font.PLAIN, 13));

        JButton btnProsesPesanan = buatTombol("Proses & Kirim Pesanan Berikutnya", WARNA_HIJAU_TOMBOL);
        btnProsesPesanan.addActionListener(e -> prosesPesananBerikutnya());

        JButton btnLihatSemuaKurir = buatTombol("Lihat Rekap Tugas Semua Kurir", WARNA_BIRU_TOMBOL);
        btnLihatSemuaKurir.addActionListener(e -> tampilkanSemuaKurir());

        isiKurir.add(lblKurirAktif);
        isiKurir.add(lblTotalAntarKurir);
        isiKurir.add(btnProsesPesanan);
        isiKurir.add(btnLihatSemuaKurir);
        cardKurir.add(isiKurir, BorderLayout.CENTER);

        panelAtas.add(cardPesanan);
        panelAtas.add(cardKurir);

        JPanel cardAntrean = buatCardPanel("Daftar Antrean Pesanan Aktif (Queue FIFO)");
        taAntrean = new JTextArea();
        taAntrean.setEditable(false);
        taAntrean.setFont(new Font("Monospaced", Font.PLAIN, 13));
        taAntrean.setMargin(new java.awt.Insets(8, 8, 8, 8));
        cardAntrean.add(new JScrollPane(taAntrean), BorderLayout.CENTER);

        JPanel cardUndo = buatCardPanel(null);
        JPanel isiUndo = new JPanel(new BorderLayout(10, 0));
        isiUndo.setOpaque(false);

        lblUndoPeek = new JLabel("Aksi Terakhir (Peek): Kosong");
        lblUndoPeek.setFont(new Font("SansSerif", Font.BOLD, 13));
        lblUndoPeek.setForeground(new Color(66, 66, 66));

        JButton btnUndo = buatTombol("Undo Aksi Terakhir (Stack Pop)", WARNA_ORANYE_TOMBOL);
        btnUndo.addActionListener(e -> jalankanUndo());

        isiUndo.add(lblUndoPeek, BorderLayout.WEST);
        isiUndo.add(btnUndo, BorderLayout.EAST);
        cardUndo.add(isiUndo, BorderLayout.CENTER);

        panel.add(panelAtas, BorderLayout.NORTH);
        panel.add(cardAntrean, BorderLayout.CENTER);
        panel.add(cardUndo, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel buatTabRute() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(WARNA_LATAR);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel cardKontrol = buatCardPanel("Pencarian Rute Pengiriman dari Gudang_UMKM (Graf Berbobot)");
        JPanel isiKontrol = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        isiKontrol.setOpaque(false);

        cbRuteTujuan = new JComboBox<>();
        cbRuteTujuan.setPreferredSize(new Dimension(180, 28));

        JButton btnCariRute = buatTombol("Cari Rute Tercepat (Dijkstra)", WARNA_BIRU_TOMBOL);
        JButton btnCekBFS = buatTombol("Cek Jangkauan Wilayah (BFS)", WARNA_HIJAU_TOMBOL);

        btnCariRute.addActionListener(e -> hitungRuteDijkstra());
        btnCekBFS.addActionListener(e -> jalankanBFS());

        isiKontrol.add(new JLabel("Asal: Gudang_UMKM   |   Tujuan:"));
        isiKontrol.add(cbRuteTujuan);
        isiKontrol.add(btnCariRute);
        isiKontrol.add(btnCekBFS);
        cardKontrol.add(isiKontrol, BorderLayout.CENTER);

        JPanel cardHasil = buatCardPanel("Hasil Perhitungan Rute & Peta Koneksi Jalan");
        taHasilRute = new JTextArea();
        taHasilRute.setEditable(false);
        taHasilRute.setFont(new Font("Monospaced", Font.PLAIN, 13));
        taHasilRute.setMargin(new java.awt.Insets(10, 10, 10, 10));
        cardHasil.add(new JScrollPane(taHasilRute), BorderLayout.CENTER);

        panel.add(cardKontrol, BorderLayout.NORTH);
        panel.add(cardHasil, BorderLayout.CENTER);
        return panel;
    }

    private JPanel buatTabRekap() {
        JPanel panel = new JPanel(new BorderLayout(12, 12));
        panel.setBackground(WARNA_LATAR);
        panel.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        JPanel gridKartu = new JPanel(new GridLayout(2, 2, 16, 16));
        gridKartu.setOpaque(false);

        lblValTotalStok = new JLabel("0 Unit", SwingConstants.CENTER);
        lblValTotalAset = new JLabel("Rp0", SwingConstants.CENTER);
        lblValStokMakanan = new JLabel("0 Unit", SwingConstants.CENTER);
        lblValStokMinuman = new JLabel("0 Unit", SwingConstants.CENTER);

        gridKartu.add(buatKartuStatistik("TOTAL UNIT STOK GUDANG", lblValTotalStok, WARNA_HIJAU_TUA));
        gridKartu.add(buatKartuStatistik("TOTAL NILAI ASET GUDANG", lblValTotalAset, WARNA_BIRU_TOMBOL));
        gridKartu.add(buatKartuStatistik("STOK KATEGORI MAKANAN", lblValStokMakanan, WARNA_ORANYE_TOMBOL));
        gridKartu.add(buatKartuStatistik("STOK KATEGORI MINUMAN", lblValStokMinuman, new Color(0, 131, 143)));

        JButton btnHitungRekap = buatTombol("Hitung Ulang Rekap Gudang (Rekursif)", WARNA_HIJAU_TOMBOL);
        btnHitungRekap.setPreferredSize(new Dimension(280, 38));
        btnHitungRekap.addActionListener(e -> perbaruiRekapRekursif());

        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelTombol.setOpaque(false);
        panelTombol.add(btnHitungRekap);

        panel.add(gridKartu, BorderLayout.CENTER);
        panel.add(panelTombol, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel buatKartuStatistik(String judul, JLabel labelNilai, Color warnaAksen) {
        JPanel card = new JPanel(new BorderLayout(6, 6));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(4, 1, 1, 1, warnaAksen),
                BorderFactory.createEmptyBorder(18, 16, 18, 16)));

        JLabel lblJudul = new JLabel(judul, SwingConstants.CENTER);
        lblJudul.setFont(new Font("SansSerif", Font.BOLD, 13));
        lblJudul.setForeground(new Color(97, 97, 97));

        labelNilai.setFont(new Font("SansSerif", Font.BOLD, 28));
        labelNilai.setForeground(warnaAksen);

        card.add(lblJudul, BorderLayout.NORTH);
        card.add(labelNilai, BorderLayout.CENTER);
        return card;
    }

    private void muatSemuaTampilan() {
        perbaruiLabelKodeOtomatis();
        tampilkanProdukDiTabel(listProduk.getAll());
        perbaruiDropdownProduk();
        perbaruiDropdownLokasi();
        perbaruiInfoKurir();
        perbaruiTampilanAntrean();
        perbaruiInfoUndo();
        tampilkanKoneksiAwalGraf();
        perbaruiRekapRekursif();
        perbaruiStatusBar();
    }

    private void perbaruiStatusBar() {
        Kurir aktif = listKurir.getKurirAktif();
        String teksKurir = (aktif != null) ? aktif.getIdKurir() + " - " + aktif.getNama() : "Tidak ada";
        AksiUndo terakhir = stackUndo.peek();
        String teksUndo = (terakhir != null) ? terakhir.getDeskripsiSingkat() : "Kosong";

        lblStatusBar.setText("Total: " + listProduk.getSize() + " Produk Terdaftar   |   "
                + "Stack Undo: " + teksUndo + "   |   "
                + "Giliran Kurir Aktif: " + teksKurir);
    }

    private void perbaruiLabelKodeOtomatis() {
        String kategori = (String) cbKategori.getSelectedItem();
        if ("Makanan".equals(kategori)) {
            lblKodeOtomatis.setText(String.format("MAKANAN-%03d", counterMakanan + 1));
        } else {
            lblKodeOtomatis.setText(String.format("MINUMAN-%03d", counterMinuman + 1));
        }
    }

    private void tampilkanProdukDiTabel(Produk[] daftar) {
        modelTabelProduk.setRowCount(0);
        for (Produk p : daftar) {
            modelTabelProduk.addRow(new Object[]{
                p.getKodeProduk(),
                p.getNama(),
                p.getKategori(),
                formatRupiah.format(p.getHarga()),
                p.getStok()
            });
        }
    }

    private void perbaruiDropdownProduk() {
        cbPilihProduk.removeAllItems();
        for (Produk p : listProduk.getAll()) {
            cbPilihProduk.addItem(p.getKodeProduk() + " - " + p.getNama());
        }
    }

    private void perbaruiDropdownLokasi() {
        cbLokasiTujuan.removeAllItems();
        cbRuteTujuan.removeAllItems();
        for (String simpul : grafRute.getDaftarSimpul()) {
            if (!"Gudang_UMKM".equals(simpul)) {
                cbLokasiTujuan.addItem(simpul);
                cbRuteTujuan.addItem(simpul);
            }
        }
    }

    private void perbaruiInfoKurir() {
        Kurir aktif = listKurir.getKurirAktif();
        if (aktif != null) {
            lblKurirAktif.setText(aktif.toString());
            lblTotalAntarKurir.setText("Total Pengantaran Kurir Ini: " + aktif.getTotalAntar() + " kali");
        } else {
            lblKurirAktif.setText("Tidak ada kurir");
            lblTotalAntarKurir.setText("-");
        }
    }

    private void perbaruiTampilanAntrean() {
        taAntrean.setText(queuePesanan.print());
    }

    private void perbaruiInfoUndo() {
        AksiUndo terakhir = stackUndo.peek();
        if (terakhir != null) {
            lblUndoPeek.setText("Aksi Terakhir (Peek): " + terakhir.getDeskripsiSingkat());
        } else {
            lblUndoPeek.setText("Aksi Terakhir (Peek): Kosong");
        }
    }

    private void tampilkanKoneksiAwalGraf() {
        taHasilRute.setText("Daftar Koneksi Jalan (8 Lokasi, 12 Jalan):\n" + grafRute.getDaftarKoneksi());
    }

    private void tambahProduk(boolean diDepan) {
        String kategori = (String) cbKategori.getSelectedItem();
        String nama = tfNamaProduk.getText().trim();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama produk tidak boleh kosong.");
            return;
        }

        try {
            double harga = Double.parseDouble(tfHargaProduk.getText().trim());
            int stok = Integer.parseInt(tfStokProduk.getText().trim());
            if (harga <= 0 || stok < 0) {
                JOptionPane.showMessageDialog(this, "Harga harus > 0 dan stok tidak boleh negatif.");
                return;
            }

            String kodeBaru;
            if ("Makanan".equals(kategori)) {
                counterMakanan++;
                kodeBaru = String.format("MAKANAN-%03d", counterMakanan);
            } else {
                counterMinuman++;
                kodeBaru = String.format("MINUMAN-%03d", counterMinuman);
            }

            Produk produkBaru = new Produk(kodeBaru, nama, kategori, harga, stok);
            if (diDepan) {
                listProduk.insertDepan(produkBaru);
            } else {
                listProduk.insertBelakang(produkBaru);
            }
            bstProduk.insert(produkBaru);
            stackUndo.push(new AksiUndo("TAMBAH_PRODUK", produkBaru, null, null));

            tfNamaProduk.setText("");
            tfHargaProduk.setText("");
            tfStokProduk.setText("");

            perbaruiLabelKodeOtomatis();
            tampilkanProdukDiTabel(listProduk.getAll());
            perbaruiDropdownProduk();
            perbaruiInfoUndo();
            perbaruiRekapRekursif();
            perbaruiStatusBar();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Harga dan stok harus berupa angka yang valid.");
        }
    }

    private void hapusProdukTerpilih() {
        int baris = tabelProduk.getSelectedRow();
        if (baris == -1) {
            JOptionPane.showMessageDialog(this, "Pilih satu baris produk di tabel terlebih dahulu.");
            return;
        }
        String kode = (String) modelTabelProduk.getValueAt(baris, 0);
        listProduk.hapus(kode);
        bstProduk.hapus(kode);

        tampilkanProdukDiTabel(listProduk.getAll());
        perbaruiDropdownProduk();
        perbaruiRekapRekursif();
        perbaruiStatusBar();
        JOptionPane.showMessageDialog(this, "Produk " + kode + " berhasil dihapus.");
    }

    private void cariProdukBST() {
        String kode = tfCariKode.getText().trim();
        if (kode.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Masukkan kode produk yang dicari.");
            return;
        }
        Produk hasil = bstProduk.search(kode);
        if (hasil != null) {
            tampilkanProdukDiTabel(new Produk[]{hasil});
        } else {
            JOptionPane.showMessageDialog(this, "Kode produk '" + kode + "' tidak ditemukan di BST.");
        }
    }

    private void cariProdukList() {
        String kata = tfCariNama.getText().trim();
        if (kata.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Masukkan kata kunci nama produk.");
            return;
        }
        Produk[] hasil = listProduk.cariByNama(kata);
        if (hasil.length > 0) {
            tampilkanProdukDiTabel(hasil);
        } else {
            JOptionPane.showMessageDialog(this, "Tidak ada produk dengan nama '" + kata + "'.");
        }
    }

    private void tampilkanMinMaxBST() {
        Produk min = bstProduk.findMin();
        Produk max = bstProduk.findMax();
        if (min == null || max == null) {
            JOptionPane.showMessageDialog(this, "Data produk masih kosong.");
            return;
        }
        JOptionPane.showMessageDialog(this,
                "Kode Terkecil (Min): " + min.toString() + "\n"
                + "Kode Terbesar (Max): " + max.toString());
    }

    private void tambahPesananBaru() {
        if (queuePesanan.isFull()) {
            JOptionPane.showMessageDialog(this, "Antrean pesanan penuh!");
            return;
        }
        String namaPelanggan = tfNamaPelanggan.getText().trim();
        if (namaPelanggan.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama pemesan tidak boleh kosong.");
            return;
        }

        String itemTerpilih = (String) cbPilihProduk.getSelectedItem();
        if (itemTerpilih == null) {
            return;
        }
        String kodeProduk = itemTerpilih.split(" - ")[0];
        Produk produk = bstProduk.search(kodeProduk);

        try {
            int jumlah = Integer.parseInt(tfJumlahBeli.getText().trim());
            if (jumlah <= 0) {
                JOptionPane.showMessageDialog(this, "Jumlah beli harus lebih dari 0.");
                return;
            }
            if (produk.getStok() < jumlah) {
                JOptionPane.showMessageDialog(this, "Stok tidak mencukupi. Sisa stok: " + produk.getStok());
                return;
            }

            counterPesanan++;
            String idPesanan = String.format("ORD-%03d", counterPesanan);
            String tujuan = (String) cbLokasiTujuan.getSelectedItem();
            double totalHarga = produk.getHarga() * jumlah;

            produk.setStok(produk.getStok() - jumlah);
            Pesanan pesananBaru = new Pesanan(idPesanan, namaPelanggan, kodeProduk, jumlah, totalHarga, tujuan);

            queuePesanan.enqueue(pesananBaru);
            stackUndo.push(new AksiUndo("TAMBAH_PESANAN", produk, pesananBaru, null));

            tfNamaPelanggan.setText("");
            tfJumlahBeli.setText("1");

            tampilkanProdukDiTabel(listProduk.getAll());
            perbaruiTampilanAntrean();
            perbaruiInfoUndo();
            perbaruiRekapRekursif();
            perbaruiStatusBar();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Jumlah beli harus berupa angka.");
        }
    }

    private void prosesPesananBerikutnya() {
        if (queuePesanan.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tidak ada pesanan di dalam antrean.");
            return;
        }

        Kurir kurirBertugas = listKurir.getKurirAktif();
        if (kurirBertugas == null) {
            JOptionPane.showMessageDialog(this, "Tidak ada kurir yang tersedia.");
            return;
        }

        Pesanan diproses = queuePesanan.dequeue();
        diproses.setStatus("Dikirim");
        diproses.setInfoKurir(kurirBertugas.toString());

        listKurir.putarBerikutnya();
        stackUndo.push(new AksiUndo("PROSES_KIRIM", null, diproses, kurirBertugas));

        String rute = grafRute.dijkstra("Gudang_UMKM", diproses.getLokasiTujuan());

        perbaruiInfoKurir();
        perbaruiTampilanAntrean();
        perbaruiInfoUndo();
        perbaruiStatusBar();

        JOptionPane.showMessageDialog(this,
                "Pesanan Berhasil Diproses!\n"
                + "ID Pesanan : " + diproses.getIdPesanan() + "\n"
                + "Pemesan    : " + diproses.getNamaPelanggan() + "\n"
                + "Kurir      : " + kurirBertugas.toString() + "\n\n"
                + rute);
    }

    private void tampilkanSemuaKurir() {
        StringBuilder sb = new StringBuilder("Daftar Mitra Kurir Gojek:\n\n");
        for (Kurir k : listKurir.getAll()) {
            sb.append(k.toString())
                    .append(" -> Total Antar: ")
                    .append(k.getTotalAntar())
                    .append(" kali\n");
        }
        JOptionPane.showMessageDialog(this, sb.toString());
    }

    private void jalankanUndo() {
        AksiUndo aksi = stackUndo.pop();
        if (aksi == null) {
            JOptionPane.showMessageDialog(this, "Tidak ada aksi untuk dibatalkan (Stack kosong).");
            return;
        }

        String jenis = aksi.getJenisAksi();
        if ("TAMBAH_PRODUK".equals(jenis)) {
            Produk p = aksi.getDataProduk();
            listProduk.hapus(p.getKodeProduk());
            bstProduk.hapus(p.getKodeProduk());
            JOptionPane.showMessageDialog(this, "Undo berhasil: Produk " + p.getKodeProduk() + " dibatalkan.");
        } else if ("TAMBAH_PESANAN".equals(jenis)) {
            Pesanan psn = aksi.getDataPesanan();
            Produk p = aksi.getDataProduk();
            queuePesanan.hapusById(psn.getIdPesanan());
            p.setStok(p.getStok() + psn.getJumlah());
            JOptionPane.showMessageDialog(this, "Undo berhasil: Pesanan " + psn.getIdPesanan() + " dibatalkan dan stok dikembalikan.");
        } else if ("PROSES_KIRIM".equals(jenis)) {
            Pesanan psn = aksi.getDataPesanan();
            psn.setStatus("Menunggu");
            psn.setInfoKurir("-");
            queuePesanan.enqueueDepan(psn);
            listKurir.kembalikanGiliranSebelumnya();
            JOptionPane.showMessageDialog(this, "Undo berhasil: Pengiriman " + psn.getIdPesanan() + " dikembalikan ke antrean.");
        }

        tampilkanProdukDiTabel(listProduk.getAll());
        perbaruiDropdownProduk();
        perbaruiInfoKurir();
        perbaruiTampilanAntrean();
        perbaruiInfoUndo();
        perbaruiRekapRekursif();
        perbaruiStatusBar();
    }

    private void hitungRuteDijkstra() {
        String tujuan = (String) cbRuteTujuan.getSelectedItem();
        if (tujuan == null) {
            return;
        }
        String hasil = grafRute.dijkstra("Gudang_UMKM", tujuan);
        taHasilRute.setText(hasil + "\n\nDaftar Koneksi Jalan:\n" + grafRute.getDaftarKoneksi());
    }

    private void jalankanBFS() {
        String hasil = grafRute.bfs("Gudang_UMKM");
        taHasilRute.setText(hasil + "\n\nDaftar Koneksi Jalan:\n" + grafRute.getDaftarKoneksi());
    }

    private void perbaruiRekapRekursif() {
        int totalStok = RekursiHelper.hitungTotalStok(listProduk.getHead());
        double totalNilai = RekursiHelper.hitungTotalNilaiAset(listProduk.getHead());
        int stokMakanan = RekursiHelper.hitungStokPerKategori(bstProduk.getRoot(), "Makanan");
        int stokMinuman = RekursiHelper.hitungStokPerKategori(bstProduk.getRoot(), "Minuman");

        lblValTotalStok.setText(totalStok + " Unit");
        lblValTotalAset.setText(formatRupiah.format(totalNilai));
        lblValStokMakanan.setText(stokMakanan + " Unit");
        lblValStokMinuman.setText(stokMinuman + " Unit");
    }
}
