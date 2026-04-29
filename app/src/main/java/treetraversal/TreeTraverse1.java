package treetraversal;
import java.util.LinkedList;
import java.util.Queue;

class Node {
    int value;
    Node left, right;
    Node(int value){
        this.value = value;
    }
}
public class TreeTraverse1 {
    static void lala(Node root) {
        if (root == null) return;

        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            for (int i = queue.size(); i > 0; i--) {
                Node node = queue.poll();
                if (node.left == null && node.right == null)
                    System.out.print(node.value + " ");
                if (node.left  != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
        }
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.right = new Node(6);
        root.left.left.left = new Node(8);
        root.left.left.right= new Node(9);

        lala(root);
    }
}