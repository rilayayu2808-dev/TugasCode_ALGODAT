class Node {
    int data;
    Node prev; // penunjuk ke node sebelumnya
    Node next; // penunjuk ke node sesudahnya

    Node(int data) {
        this.data = data;
    }
}

public class SimpleDoublyLinkedList {
    Node head;

    
    public void tambah(int dataBaru, int posisi) {
        Node baru = new Node(dataBaru);

        if (head == null) {
            head = baru;
            return;
        }

        // AWAL
        if (posisi == 0) {
            baru.next = head;
            head.prev = baru;
            head = baru;
            return;
        }

        // AKHIR
        if (posisi < 0) {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = baru;
            baru.prev = current;
            return;
        }

        // TENGAH
        Node current = head;
        for (int i = 0; i < posisi - 1 && current.next != null; i++) {
            current = current.next;      
        }
        baru.next = current.next;
        baru.prev = current;
        if (current.next != null) {
            current.next.prev = baru;
        }
        current.next = baru;
    }

    
    public void hapus(int posisi) {
        if (head == null) return;

        // AWAL
        if (posisi == 0) {
            head = head.next;
            if (head != null) {
                head.prev = null;
            }
            return;
        }

        // AKHIR
        if (posisi < 0) {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            if (current.prev == null) {  
                head = null;
            } else {
                current.prev.next = null;
            }
            return;
        }

        // TENGAH
        Node current = head;
        for (int i = 0; i < posisi && current != null; i++) {
            current = current.next;      
        }
        if (current == null) return;     

        current.prev.next = current.next;
        if (current.next != null) {
            current.next.prev = current.prev;
        }
    }

    public void cetakMaju() {
        Node current = head;
        System.out.print("Maju: ");
        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public void cetakMundur() {
        if (head == null) return;

        Node current = head;
        while (current.next != null) {
            current = current.next;
        }

        System.out.print("Mundur: ");
        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.prev;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        SimpleDoublyLinkedList list = new SimpleDoublyLinkedList();

        list.tambah(20, -1);  
        list.tambah(30, -1); 
        list.tambah(10, 0);  
        list.cetakMaju();     
        list.cetakMundur();   

        list.tambah(25, 2);   
        list.cetakMaju();     

        list.hapus(0);        
        list.cetakMaju();     

        list.hapus(1);        
        list.cetakMaju();   

        list.hapus(-1);       
        list.cetakMaju();     
        list.cetakMundur();   
    }
}