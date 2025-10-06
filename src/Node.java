class Node {
    String nama_ikan;
    String kelangkaan;
    String lokasi;
    float ukuran;
    Node next;
    
    public Node(String nama_ikan, String kelangkaan, String lokasi, float ukuran) {
        this.nama_ikan = nama_ikan;
        this.kelangkaan = kelangkaan;
        this.lokasi = lokasi;
        this.ukuran = ukuran;
        this.next = null;
    }
}