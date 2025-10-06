class JalinanTakdir {
    Node head;
    
    public void addFirst(String nama_ikan, String kelangkaan, String lokasi, float ukuran) {
        Node newNode = new Node(nama_ikan, kelangkaan, lokasi, ukuran);
        if (head == null) {
            head = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
    }
    
    public void addLast(String nama_ikan, String kelangkaan, String lokasi, float ukuran) {
        Node newNode = new Node(nama_ikan, kelangkaan, lokasi, ukuran);
        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode; //node trakhir nunjuk ke node barunya
        }
    }
    
    public void deleteFirst() {
        if (head != null) {
            head = head.next; // head yang sekarang nunjuk ke node kedua, karena node pertamanya di hapus
        }
    }

    public void deleteLast() {
        if (head == null) return; //kalo linked listnya kosong jadi gada yg perlu di hapus
        
        if (head.next == null) {
            head = null; // kalo nodenya cuma 1 jadi node nya disetting jadi null
            return;
        }
        
        Node temp = head;
        while (temp.next.next != null) { //berhenti sebelum node terakhir
            temp = temp.next;
        }
        temp.next = null; //ngapus node terakhir
    }
    
    public void display() {
        Node temp = head;
        System.out.print("   Jalinan Takdir: [ ");
        while (temp != null) {
            System.out.print(temp.nama_ikan);
            if (temp.next != null) {
                System.out.print(" -> ");
            }
            temp = temp.next;
        }
        System.out.println(" ]");
    }
    
    public void displayAll() {
        Node temp = head;
        int tambah = 1;
        while (temp != null) {
            System.out.println(tambah + ". Nama Ikan : " + temp.nama_ikan);
            System.out.println("   Kelangkaan: " + temp.kelangkaan);
            System.out.println("   Lokasi    : " + temp.lokasi);
            System.out.println("   Ukuran    : " + temp.ukuran);
            System.out.println();
            temp = temp.next;
            tambah++;
        }
    }
}