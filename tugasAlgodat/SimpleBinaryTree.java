class NodeTree {
    int data;
    NodeTree kiri, kanan;

    NodeTree(int data) {
        this.data = data;
    }
}

public class SimpleBinaryTree {
    NodeTree root;

    public void tambah(int dataBaru) {
        root = tambah(root, dataBaru);
    }

    private NodeTree tambah(NodeTree node, int dataBaru) {
        if (node == null) return new NodeTree(dataBaru);
        if (dataBaru < node.data) node.kiri = tambah(node.kiri, dataBaru);
        else if (dataBaru > node.data) node.kanan = tambah(node.kanan, dataBaru);
        return node;
    }

    public boolean cari(int data) {
        NodeTree current = root;
        while (current != null) {
            if (data == current.data) return true;
            current = (data < current.data) ? current.kiri : current.kanan;
        }
        return false;
    }

    public void preorder() {
        preorder(root);
    }

    private void preorder(NodeTree node) {
        if (node == null) return;
        System.out.print(node.data + " ");
        preorder(node.kiri);
        preorder(node.kanan);
    }

    public void inorder() {
        inorder(root);
    }

    private void inorder(NodeTree node) {
        if (node == null) return;
        inorder(node.kiri);
        System.out.print(node.data + " ");
        inorder(node.kanan);
    }

    public void postorder() {
        postorder(root);
    }

    private void postorder(NodeTree node) {
        if (node == null) return;
        postorder(node.kiri);
        postorder(node.kanan);
        System.out.print(node.data + " ");
    }

    public static void main(String[] args) {
        SimpleBinaryTree tree = new SimpleBinaryTree();

        tree.tambah(50);
        tree.tambah(30);
        tree.tambah(70);
        tree.tambah(20);
        tree.tambah(40);
        tree.tambah(60);
        tree.tambah(80);

        System.out.print("Preorder  : "); tree.preorder();  System.out.println();
        System.out.print("Inorder   : "); tree.inorder();   System.out.println();
        System.out.print("Postorder : "); tree.postorder(); System.out.println();

        System.out.println("Cari 60   : " + tree.cari(60));
        System.out.println("Cari 65   : " + tree.cari(65));
    }
}
