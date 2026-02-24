import time

class Node:
    def __init__(self, data):
        self.data = data
        self.next = None
        self.prev = None


class CircularDoublyLinkedList:
    def __init__(self):
        self.head = None
        self.tail = None
        self.size = 0
    
    # Insert berita baru di akhir
    def insert(self, data):
        new_node = Node(data)
        
        if self.head is None:
            self.head = new_node
            self.tail = new_node
            self.head.next = self.head
            self.head.prev = self.head
        else:
            self.tail.next = new_node
            new_node.prev = self.tail
            new_node.next = self.head
            self.head.prev = new_node
            self.tail = new_node
        
        self.size += 1
        print("Berita berhasil ditambahkan!")
    
    # Hapus berita berdasarkan nomor urut
    def delete(self, position):
        if self.head is None:
            print("Linked list kosong!")
            return
        
        if position < 1 or position > self.size:
            print("Nomor urut tidak valid!")
            return
        
        current = self.head
        
        # Jika hanya satu node
        if self.size == 1:
            self.head = None
            self.tail = None
        else:
            # Cari node pada posisi yang dituju
            for i in range(1, position):
                current = current.next
            
            prev_node = current.prev
            next_node = current.next
            
            prev_node.next = next_node
            next_node.prev = prev_node
            
            # Jika yang dihapus adalah head
            if current == self.head:
                self.head = next_node
            
            # Jika yang dihapus adalah tail
            if current == self.tail:
                self.tail = prev_node
        
        self.size -= 1
        print(f"Berita nomor {position} berhasil dihapus!")
    
    # Tampilkan berita secara forward
    def display_forward(self):
        if self.head is None:
            print("Tidak ada berita untuk ditampilkan!")
            return
        
        print("\n=== TAMPILAN FORWARD (Depan ke Belakang) ===")
        current = self.head
        
        for i in range(1, self.size + 1):
            print(f"[{i}] {current.data}")
            time.sleep(3)  # Delay 3 detik
            current = current.next
        
        print("=== SELESAI ===\n")
    
    # Tampilkan berita secara backward
    def display_backward(self):
        if self.head is None:
            print("Tidak ada berita untuk ditampilkan!")
            return
        
        print("\n=== TAMPILAN BACKWARD (Belakang ke Depan) ===")
        current = self.tail
        
        for i in range(self.size, 0, -1):
            print(f"[{i}] {current.data}")
            time.sleep(3)  # Delay 3 detik
            current = current.prev
        
        print("=== SELESAI ===\n")
    
    # Tampilkan berita tertentu berdasarkan nomor urut
    def display_specific(self, position):
        if self.head is None:
            print("Linked list kosong!")
            return
        
        if position < 1 or position > self.size:
            print("Nomor urut tidak valid!")
            return
        
        current = self.head
        for i in range(1, position):
            current = current.next
        
        print(f"\nBerita nomor {position}: {current.data}\n")
    
    # Menampilkan semua berita (untuk referensi)
    def display_all(self):
        if self.head is None:
            print("Tidak ada berita.")
            return
        
        print("\n=== DAFTAR BERITA ===")
        current = self.head
        for i in range(1, self.size + 1):
            print(f"[{i}] {current.data}")
            current = current.next
        print("====================\n")
    
    def get_size(self):
        return self.size


def main():
    news_list = CircularDoublyLinkedList()
    
    print("=== PROGRAM TEKS BERJALAN (RUNNING TEXT) ===")
    print("Simulasi berita menggunakan Circular Doubly Linked List\n")
    
    while True:
        print("=========== MENU ===========")
        print("1. Insert berita (di akhir)")
        print("2. Hapus berita (berdasarkan nomor urut)")
        print("3. Tampilkan berita secara forward (delay 3 detik)")
        print("4. Tampilkan berita secara backward (delay 3 detik)")
        print("5. Tampilkan berita tertentu (berdasarkan nomor urut)")
        print("0. Keluar")
        
        try:
            choice = int(input("Pilihan Anda: "))
        except ValueError:
            print("Masukkan angka yang valid!\n")
            continue
        
        if choice == 1:
            news = input("Masukkan teks berita: ")
            news_list.insert(news)
            news_list.display_all()
        
        elif choice == 2:
            if news_list.get_size() == 0:
                print("Tidak ada berita untuk dihapus!")
            else:
                news_list.display_all()
                try:
                    delete_pos = int(input("Masukkan nomor berita yang akan dihapus: "))
                    news_list.delete(delete_pos)
                    news_list.display_all()
                except ValueError:
                    print("Masukkan angka yang valid!")
        
        elif choice == 3:
            news_list.display_forward()
        
        elif choice == 4:
            news_list.display_backward()
        
        elif choice == 5:
            if news_list.get_size() == 0:
                print("Tidak ada berita untuk ditampilkan!")
            else:
                news_list.display_all()
                try:
                    specific_pos = int(input("Masukkan nomor berita yang ingin ditampilkan: "))
                    news_list.display_specific(specific_pos)
                except ValueError:
                    print("Masukkan angka yang valid!")
        
        elif choice == 0:
            print("Terima kasih, program selesai!")
            break
        
        else:
            print("Pilihan tidak valid! Silakan coba lagi.")
        
        print()


if __name__ == "__main__":
    main()