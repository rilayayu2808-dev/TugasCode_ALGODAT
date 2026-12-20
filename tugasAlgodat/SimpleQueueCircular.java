class NodeQueue {
    int data;
    NodeQueue next;

    NodeQueue(int data) {
        this.data = data;
    }
}

public class SimpleQueueCircular {
    NodeQueue head;

    public void enqueue(int dataBaru) {
        NodeQueue baru = new NodeQueue(dataBaru);

        if (head == null) {
            head = baru;
            baru.next = head;
            return;
        }

        NodeQueue current = head;
        while (current.next != head) {
            current = current.next;
        }
        current.next = baru;
        baru.next = head;
    }

    public int dequeue() {
        if (head == null) {
            System.out.println("Queue kosong");
            return -1;
        }

        int data = head.data;
        if (head.next == head) {
            head = null;
            return data;
        }

        NodeQueue terakhir = head;
        while (terakhir.next != head) {
            terakhir = terakhir.next;
        }
        head = head.next;
        terakhir.next = head;
        return data;
    }

    public int depan() {
        if (head == null) {
            System.out.println("Queue kosong");
            return -1;
        }
        return head.data;
    }

    public void cetak() {
        if (head == null) {
            System.out.println("Queue kosong");
            return;
        }

        NodeQueue current = head;
        do {
            System.out.print(current.data + " -> ");
            current = current.next;
        } while (current != head);

        System.out.println("(kembali ke depan)");
    }

    public static void main(String[] args) {
        SimpleQueueCircular queue = new SimpleQueueCircular();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.cetak();                                    

        System.out.println("Depan   : " + queue.depan());   
        System.out.println("Dequeue : " + queue.dequeue()); 
        queue.cetak();                                    

        queue.dequeue();
        queue.dequeue();
        queue.dequeue();                                  
    }
}