public class CircularDoublyLinkedList {
    private Node head;
    private Node tail;
    private int size;
    
    public CircularDoublyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }
    
    // Insert berita baru di akhir
    public void insert(String data) {
        Node newNode = new Node(data);
        
        if (head == null) {
            head = newNode;
            tail = newNode;
            head.next = head;
            head.prev = head;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            newNode.next = head;
            head.prev = newNode;
            tail = newNode;
        }
        size++;
        System.out.println("Berita berhasil ditambahkan!");
    }
    
    // Hapus berita berdasarkan nomor urut
    public void delete(int position) {
        if (head == null) {
            System.out.println("Linked list kosong!");
            return;
        }
        
        if (position < 1 || position > size) {
            System.out.println("Nomor urut tidak valid!");
            return;
        }
        
        Node current = head;
        
        // Jika hanya satu node
        if (size == 1) {
            head = null;
            tail = null;
        } else {
            // Cari node pada posisi yang dituju
            for (int i = 1; i < position; i++) {
                current = current.next;
            }
            
            Node prevNode = current.prev;
            Node nextNode = current.next;
            
            prevNode.next = nextNode;
            nextNode.prev = prevNode;
            
            // Jika yang dihapus adalah head
            if (current == head) {
                head = nextNode;
            }
            
            // Jika yang dihapus adalah tail
            if (current == tail) {
                tail = prevNode;
            }
        }
        
        size--;
        System.out.println("Berita nomor " + position + " berhasil dihapus!");
    }
    
    // Tampilkan berita secara forward
    public void displayForward() throws InterruptedException {
        if (head == null) {
            System.out.println("Tidak ada berita untuk ditampilkan!");
            return;
        }
        
        System.out.println("\n=== TAMPILAN FORWARD (Depan ke Belakang) ===");
        Node current = head;
        
        for (int i = 1; i <= size; i++) {
            System.out.println("[" + i + "] " + current.data);
            Thread.sleep(3000); // Delay 3 detik
            current = current.next;
        }
        System.out.println("=== SELESAI ===\n");
    }
    
    // Tampilkan berita secara backward
    public void displayBackward() throws InterruptedException {
        if (head == null) {
            System.out.println("Tidak ada berita untuk ditampilkan!");
            return;
        }
        
        System.out.println("\n=== TAMPILAN BACKWARD (Belakang ke Depan) ===");
        Node current = tail;
        
        for (int i = size; i >= 1; i--) {
            System.out.println("[" + i + "] " + current.data);
            Thread.sleep(3000); // Delay 3 detik
            current = current.prev;
        }
        System.out.println("=== SELESAI ===\n");
    }
    
    // Tampilkan berita tertentu berdasarkan nomor urut
    public void displaySpecific(int position) {
        if (head == null) {
            System.out.println("Linked list kosong!");
            return;
        }
        
        if (position < 1 || position > size) {
            System.out.println("Nomor urut tidak valid!");
            return;
        }
        
        Node current = head;
        for (int i = 1; i < position; i++) {
            current = current.next;
        }
        
        System.out.println("\nBerita nomor " + position + ": " + current.data + "\n");
    }
    
    // Menampilkan semua berita (untuk referensi)
    public void displayAll() {
        if (head == null) {
            System.out.println("Tidak ada berita.");
            return;
        }
        
        System.out.println("\n=== DAFTAR BERITA ===");
        Node current = head;
        for (int i = 1; i <= size; i++) {
            System.out.println("[" + i + "] " + current.data);
            current = current.next;
        }
        System.out.println("====================\n");
    }
    
    public int getSize() {
        return size;
    }
}