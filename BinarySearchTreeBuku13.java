package smt2.uas;

public class BinarySearchTreeBuku13 {
    NodeBuku13 root;

    public BinarySearchTreeBuku13() {
        root = null;
    }

    // Method isEmpty() untuk mengecek apakah tree masih kosong
    public boolean isEmpty() {
        return root == null;
    }

    // Method add()
    public void add(Buku13 data) {
        NodeBuku13 newNode = new NodeBuku13(data);
        if (isEmpty()) {
            root = newNode;
        } else {
            NodeBuku13 current = root;
            while (true) {
                if (data.kodeBuku.compareTo(current.data.kodeBuku) < 0) {
                    if (current.left == null) {
                        current.left = newNode;
                        break;
                    } else {
                        current = current.left;
                    }
                } else {
                    if (current.right == null) {
                        current.right = newNode;
                        break;
                    } else {
                        current = current.right;
                    }
                }
            }
        }
    }

    // Method find()
    public boolean find(String kodeBuku) {
        NodeBuku13 current = root;
        while (current != null) {
            int cmp = kodeBuku.compareTo(current.data.kodeBuku);
            if (cmp == 0) return true;
            else if (cmp < 0) current = current.left;
            else current = current.right;
        }
        return false;
    }

    // Method traverseInOrder()
    public void traverseInOrder(NodeBuku13 node) {
        if (node != null) {
            traverseInOrder(node.left);
            node.data.tampilInformasi();
            System.out.println("---");
            traverseInOrder(node.right);
        }
    }
    // Method traversePreOrder()
    public void traversePreOrder(NodeBuku13 node) {
        if (node != null) {
            node.data.tampilInformasi();
            System.out.println("---");
            traversePreOrder(node.left);
            traversePreOrder(node.right);
        }
    }
    // Method hitungJumlahBuku()
    public int hitungJumlahBuku(NodeBuku13 node) {
        if (node == null) return 0;
        return 1 + hitungJumlahBuku(node.left) + hitungJumlahBuku(node.right);
    }
    // Method cariBukuTertua()
    public Buku13 cariBukuTertua(NodeBuku13 node) {
        if (node == null) return null;
        Buku13 tertua = node.data;
        Buku13 kiri = cariBukuTertua(node.left);
        Buku13 kanan = cariBukuTertua(node.right);
        if (kiri != null && kiri.tahunTerbit < tertua.tahunTerbit) tertua = kiri;
        if (kanan != null && kanan.tahunTerbit < tertua.tahunTerbit) tertua = kanan;
        return tertua;
    }
}
