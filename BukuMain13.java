package smt2.uas;

public class BukuMain13 {
    public static void main(String[] args) {
        BinarySearchTreeBuku13 bst = new BinarySearchTreeBuku13();

        bst.add(new Buku13("BK105", "Struktur Data", "Andi", 2020));
        bst.add(new Buku13("BK102", "Algoritma Dasar", "Budi", 2019));
        bst.add(new Buku13("BK108", "Basis Data", "Citra", 2021));
        bst.add(new Buku13("BK101", "Pemrograman Java", "Dewi", 2018));
        bst.add(new Buku13("BK104", "Sistem Operasi", "Eka", 2022));
        bst.add(new Buku13("BK107", "Jaringan Komputer", "Fajar", 2017));

        System.out.println("========== Data Buku In-Order ==========");
        bst.traverseInOrder(bst.root);

        System.out.println("\n========== Data Buku Pre-Order ==========");
        bst.traversePreOrder(bst.root);

        System.out.println("\n========== Pencarian Buku ==========");
        System.out.println("Pencarian BK104: " + (bst.find("BK104") ? "ditemukan" : "tidak ditemukan"));
        System.out.println("Pencarian BK110: " + (bst.find("BK110") ? "ditemukan" : "tidak ditemukan"));

        System.out.println("\n========== Jumlah Buku ==========");
        System.out.println("Jumlah buku: " + bst.hitungJumlahBuku(bst.root));

        System.out.println("\n========== Buku Tertua ==========");
        Buku13 tertua = bst.cariBukuTertua(bst.root);
        if (tertua != null) tertua.tampilInformasi();
    }
}