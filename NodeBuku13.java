package smt2.uas;

public class NodeBuku13 { // Class NodeBuku13 sebagai representasi satu node dalam Binary Search Tree
    Buku13 data;
    NodeBuku13 left;
    NodeBuku13 right;

    public NodeBuku13(Buku13 data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}
