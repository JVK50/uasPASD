package smt2.uas;

public class Buku13 { // Class Buku13 sebagai representasi data buku
    String kodeBuku;
    String judul;
    String penulis;
    int tahunTerbit;

    // Constructor berparameter
    public Buku13(String kodeBuku, String judul, String penulis, int tahunTerbit) {
        this.kodeBuku = kodeBuku;
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }
    // Method tampilInformasi() untuk menampilkan informasi buku secara lengkap
    public void tampilInformasi() {
        System.out.println("Kode Buku  : " + kodeBuku);
        System.out.println("Judul      : " + judul);
        System.out.println("Penulis    : " + penulis);
        System.out.println("Tahun Terbit: " + tahunTerbit);
    }
}