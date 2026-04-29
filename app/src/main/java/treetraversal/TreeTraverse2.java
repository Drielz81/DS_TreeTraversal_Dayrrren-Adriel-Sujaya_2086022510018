package treetraversal;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

class Node {
    int value;
    Node left, right;
    Node(int value) {
        this.value = value;
    }
}

public class TreeTraverse2 {
    
    static boolean yada(Node root, int targetLevel) {
        if (root == null || targetLevel < 0) return false;

        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);
        int currentLevel = 0;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();

            if (currentLevel == targetLevel) {
                for (int i = 0; i < levelSize; i++) {
                    System.out.print(queue.poll().value + " ");
                }
                return true;
            }

            for (int i = 0; i < levelSize; i++) {
                Node node = queue.poll();
                if (node.left  != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
            currentLevel++;
        }

        return false;
    }

    static Node buildTree() {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.right = new Node(6);
        root.left.left.left = new Node(7);
        root.left.left.right = new Node(8);
        root.right.right.left = new Node(9);
        root.right.right.right = new Node(10);
        root.left.left.left.left = new Node(11);
        return root;
    }

    public static void main(String[] args) {
        Node root = buildTree();
        
        Scanner scanner = new Scanner(System.in);
        System.out.print("n: ");
        int n = scanner.nextInt();
        System.out.println();
        scanner.close();

        System.out.print("Nodes di level " + n + ": ");
        boolean found = yada(root, n);

        if (!found) {
            System.out.print("(tidak ada — level " + n + " melebihi tinggi tree)");
        }

        System.out.println();
    }
}
