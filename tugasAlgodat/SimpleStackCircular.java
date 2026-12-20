class NodeStack {
    int data;
    NodeStack next;

    NodeStack(int data) {
        this.data = data;
    }
}

public class SimpleStackCircular {
    NodeStack head;

    public void push(int dataBaru) {
        NodeStack baru = new NodeStack(dataBaru);

        
        if (head == null) {
            head = baru;
            baru.next = head;
            return;
        }

        
        NodeStack terakhir = head;
        while (terakhir.next != head) {
            terakhir = terakhir.next;
        }

        baru.next = head;
        terakhir.next = baru;
        head = baru;
    }

    public int pop() {
        if (head == null) {
            System.out.println("Stack kosong");
            return -1;
        }

        int data = head.data;

        if (head.next == head) {
            head = null;
            return data;
        }

        NodeStack terakhir = head;
        while (terakhir.next != head) {
            terakhir = terakhir.next;
        }
        head = head.next;
        terakhir.next = head;
        return data;
    }

    public int peek() {
        if (head == null) {
            System.out.println("Stack kosong");
            return -1;
        }
        return head.data;
    }

    public void cetak() {
        if (head == null) {
            System.out.println("Stack kosong");
            return;
        }

        NodeStack current = head;
        do {
            System.out.print(current.data + " -> ");
            current = current.next;
        } while (current != head);

        System.out.println("(kembali ke puncak)");
    }

    public static void main(String[] args) {
        SimpleStackCircular stack = new SimpleStackCircular();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.cetak();                                

        System.out.println("Peek : " + stack.peek()); 
        System.out.println("Pop  : " + stack.pop());  
        stack.cetak();                                

        stack.pop();
        stack.pop();
        stack.pop();                                  
    }
}