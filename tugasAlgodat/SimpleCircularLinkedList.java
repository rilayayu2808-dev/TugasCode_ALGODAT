class NodeCircular {
    int data;
    NodeCircular next;

    NodeCircular(int data) {
        this.data = data;
    }
}

public class SimpleCircularLinkedList {
    NodeCircular head;

   
    public void tambah(int dataBaru) {
        tambah(dataBaru, -1);
    }

    
    public void tambah(int dataBaru, int posisi) {
        NodeCircular baru = new NodeCircular(dataBaru);

        // AWAL 
        if (head == null) {          
            head = baru;
            baru.next = head;        
            return;
        }

        // TENGAH
        if (posisi > 0) {
            NodeCircular current = head;
            for (int i = 0; i < posisi - 1 && current.next != head; i++) {
                current = current.next;     
            }
            baru.next = current.next;        
            current.next = baru;             
            return;
        }

        // AKHIR 
        NodeCircular current = head;
        while (current.next != head) { 
            current = current.next;
        }
        current.next = baru;           
        baru.next = head;            
    }

    
    public void hapus(int dataHapus) {
        hapus(dataHapus, -1);
    }

    
    public void hapus(int dataHapus, int posisi) {
        if (head == null) return;

        // AWAL
        if (head.next == head) {     
            if (posisi < 0 && head.data == dataHapus) {
                head = null;
            }
            return;
        }

       
        if (posisi < 0 && head.data == dataHapus) { 
            NodeCircular terakhir = head;
            while (terakhir.next != head) {
                terakhir = terakhir.next;
            }
            head = head.next;         
            terakhir.next = head;     
            return;
        }

        // TENGAH
        if (posisi > 0) {
            NodeCircular current = head;
            for (int i = 0; i < posisi - 1 && current.next != head; i++) {
                current = current.next;      
            }
            if (current.next != head) {
                current.next = current.next.next; 
            }
            return;
        }

        // AKHIR 
        NodeCircular current = head;
        while (current.next != head && current.next.data != dataHapus) {
            current = current.next;
        }

        if (current.next != head) {
            current.next = current.next.next; 
        }
    }

    public void cetak() {
        if (head == null) {
            System.out.println("List kosong");
            return;
        }

        NodeCircular current = head;
        do {
            System.out.print(current.data + " -> ");
            current = current.next;
        } while (current != head);

        System.out.println("(kembali ke head)");
    }

    public static void main(String[] args) {
        SimpleCircularLinkedList list = new SimpleCircularLinkedList();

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