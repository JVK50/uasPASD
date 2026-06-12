package smt2.uas;

public class BukuMain13 {
    public static void main(String[] args) {
        // Membuat objek BST kosong untuk menyimpan data buku
        BinarySearchTreeBuku13 bst = new BinarySearchTreeBuku13();
        // Memasukkan data awal 6 buku ke dalam BST menggunakan method add()
        // Urutan insert menentukan struktur tree (root = BK105)
        bst.add(new Buku13("BK105", "Struktur Data", "Andi", 2020));
        bst.add(new Buku13("BK102", "Algoritma Dasar", "Budi", 2019));
        bst.add(new Buku13("BK108", "Basis Data", "Citra", 2021));
        bst.add(new Buku13("BK101", "Pemrograman Java", "Dewi", 2018));
        bst.add(new Buku13("BK104", "Sistem Operasi", "Eka", 2022));
        bst.add(new Buku13("BK107", "Jaringan Komputer", "Fajar", 2017));

        // Perintah 1: Tampilkan semua buku dengan In-Order traversal
        // Hasil akan terurut ascending: BK101, BK102, BK104, BK105, BK107, BK108
        System.out.println("========== Data Buku In-Order ==========");
        bst.traverseInOrder(bst.root);

        // Perintah 2: Tampilkan semua buku dengan Pre-Order traversal
        // Urutan: BK105, BK102, BK101, BK104, BK108, BK107
        System.out.println("\n========== Data Buku Pre-Order ==========");
        bst.traversePreOrder(bst.root);

        // Perintah 3: Cari buku dengan kode BK104
        // BK104 ada di tree → seharusnya menampilkan "ditemukan"
        System.out.println("\n========== Pencarian Buku ==========");
        System.out.println("Pencarian BK104: " + (bst.find("BK104") ? "ditemukan" : "tidak ditemukan"));
        // Perintah 4: Cari buku dengan kode BK110
        // BK110 tidak ada di tree → seharusnya menampilkan "tidak ditemukan"
        System.out.println("Pencarian BK110: " + (bst.find("BK110") ? "ditemukan" : "tidak ditemukan"));

        // Perintah 5: Hitung dan tampilkan total seluruh buku dalam tree
        // Total = 6 buku sesuai data yang dimasukkan
        System.out.println("\n========== Jumlah Buku ==========");
        System.out.println("Jumlah buku: " + bst.hitungJumlahBuku(bst.root));

        // Perintah 6: Cari dan tampilkan buku dengan tahun terbit paling lama
        // Buku tertua = BK107 (Jaringan Komputer, Fajar, 2017)
        System.out.println("\n========== Buku Tertua ==========");
        Buku13 tertua = bst.cariBukuTertua(bst.root);
        if (tertua != null) tertua.tampilInformasi();
    }
}