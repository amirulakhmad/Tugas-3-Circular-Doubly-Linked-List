import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CircularDoublyLinkedList newsList = new CircularDoublyLinkedList();
        Scanner scanner = new Scanner(System.in);
        int choice;
        
        System.out.println("=== PROGRAM TEKS BERJALAN (RUNNING TEXT) ===");
        System.out.println("Simulasi berita menggunakan Circular Doubly Linked List\n");
        
        do {
            System.out.println("=========== MENU ===========");
            System.out.println("1. Insert berita (di akhir)");
            System.out.println("2. Hapus berita (berdasarkan nomor urut)");
            System.out.println("3. Tampilkan berita secara forward (delay 3 detik)");
            System.out.println("4. Tampilkan berita secara backward (delay 3 detik)");
            System.out.println("5. Tampilkan berita tertentu (berdasarkan nomor urut)");
            System.out.println("0. Keluar");
            System.out.print("Pilihan Anda: ");
            
            choice = scanner.nextInt();
            scanner.nextLine(); // Membersihkan buffer
            
            switch (choice) {
                case 1:
                    System.out.print("Masukkan teks berita: ");
                    String news = scanner.nextLine();
                    newsList.insert(news);
                    newsList.displayAll();
                    break;
                    
                case 2:
                    if (newsList.getSize() == 0) {
                        System.out.println("Tidak ada berita untuk dihapus!");
                        break;
                    }
                    newsList.displayAll();
                    System.out.print("Masukkan nomor berita yang akan dihapus: ");
                    int deletePos = scanner.nextInt();
                    newsList.delete(deletePos);
                    newsList.displayAll();
                    break;
                    
                case 3:
                    try {
                        newsList.displayForward();
                    } catch (InterruptedException e) {
                        System.out.println("Terjadi gangguan pada tampilan!");
                    }
                    break;
                    
                case 4:
                    try {
                        newsList.displayBackward();
                    } catch (InterruptedException e) {
                        System.out.println("Terjadi gangguan pada tampilan!");
                    }
                    break;
                    
                case 5:
                    if (newsList.getSize() == 0) {
                        System.out.println("Tidak ada berita untuk ditampilkan!");
                        break;
                    }
                    newsList.displayAll();
                    System.out.print("Masukkan nomor berita yang ingin ditampilkan: ");
                    int specificPos = scanner.nextInt();
                    newsList.displaySpecific(specificPos);
                    break;
                    
                case 0:
                    System.out.println("Terima kasih, program selesai!");
                    break;
                    
                default:
                    System.out.println("Pilihan tidak valid! Silakan coba lagi.");
            }
            
            System.out.println();
        } while (choice != 0);
        
        scanner.close();
    }
}