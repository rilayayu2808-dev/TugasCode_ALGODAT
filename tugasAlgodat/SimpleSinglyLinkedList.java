class NodeSatu {
    int data;
    NodeSatu next;

    NodeSatu(int data) {
        this.data = data;
    }
}

public class SimpleSinglyLinkedList {
    NodeSatu head;

   
    public void tambah(int dataBaru) {
        tambah(dataBaru, -1);
    }

    
    public void tambah(int dataBaru, int posisi) {
        NodeSatu baru = new NodeSatu(dataBaru);

        // AWAL 
        if (head == null) {          
            head = baru;
            return;
        }

        // TENGAH
        if (posisi > 0) {
            NodeSatu current = head;
            for (int i = 0; i < posisi - 1 && current.next != null; i++) {
                current = current.next;     
            }
            baru.next = current.next;        
            current.next = baru;             
            return;
        }

        // AKHIR 
        NodeSatu current = head;
        while (current.next != null) { 
            current = current.next;
        }
        current.next = baru;           
    }

    
    public void hapus(int dataHapus) {
        hapus(dataHapus, -1);
    }

  
    public void hapus(int dataHapus, int posisi) {
        if (head == null) return;

        // AWAL 
        if (posisi < 0 && head.data == dataHapus) { 
            head = head.next;
            return;
        }

        // TENGAH
        if (posisi > 0) {
            NodeSatu current = head;
            for (int i = 0; i < posisi - 1 && current.next != null; i++) {
                current = current.next;     
            }
            if (current.next != null) {
                current.next = current.next.next; 
            }
            return;
        }

        // AKHIR 
        NodeSatu current = head;
        while (current.next != null && current.next.data != dataHapus) {
            current = current.next;
        }

        if (current.next != null) {
            current.next = current.next.next; 
        }
    }

    public void cetak() {
        NodeSatu current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        SimpleSinglyLinkedList list = new SimpleSinglyLinkedList();

        list.tambah(10);
        list.tambah(20);
        list.tambah(30);
        list.cetak();  

        list.hapus(20);
        list.cetak();  

        list.tambah(25, 1);   
        list.cetak();         

        list.hapus(0, 1);     
        list.cetak();        
    }
}