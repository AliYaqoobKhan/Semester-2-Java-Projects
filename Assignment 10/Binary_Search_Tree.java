import java.io.*;
import java.util.*;

public class Binary_Search_Tree {

    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        int[][] treeNodes = loadTreeFromFile("bst.csv");

        while (true) {
            System.out.print("\n\n================ BINARY SEARCH TREE MENU ================\n");
System.out.print(" 1  Show All Leaf Nodes\n");
System.out.print(" 2  Search for a Value\n");
System.out.print(" 3  Display Parent & Children of a Node\n");
System.out.print(" 4  Perform In-Order Traversal\n");
System.out.print(" 5  Exit Program\n");
System.out.print("\nPlease enter your choice (1-5): ");


            int choice = input.nextInt();
            switch (choice) {
                case 1:
                    displayLeafNodes(treeNodes);
                    break;

                case 2:
                    System.out.print("\nEnter value to search: ");
                    int searchValue = input.nextInt();
                    int searchIndex = searchNode(treeNodes, searchValue, 0);
                    System.out.println((searchIndex != -1) ? " Found at index: " + searchIndex : " Not found!");
                    break;

                case 3:
                    System.out.print("\nEnter value: ");
                    int nodeValue = input.nextInt();
                    showParentAndChildren(treeNodes, nodeValue);
                    break;

                case 4:
                    System.out.print("\nIn-Order Traversal:  ");
                    inOrderTraversal(treeNodes, 0);
                    System.out.println();
                    break;

                case 5:
                    saveTreeToFile(treeNodes, "bst.csv");
                    System.out.println("\nSaved & Exited.\n");
                    return;

                default:
                    System.out.println("\nInvalid Choice!");
            }
        }
    }

    static int[][] loadTreeFromFile(String filename) throws Exception {
        Scanner fileScanner = new Scanner(new File(filename));
        List<int[]> nodesList = new ArrayList<>();

        while (fileScanner.hasNextLine()) {
            String[] parts = fileScanner.nextLine().split(",");
            nodesList.add(new int[]{Integer.parseInt(parts[0]), Integer.parseInt(parts[1]), Integer.parseInt(parts[2])});
        }

        fileScanner.close();
        return nodesList.toArray(new int[0][0]);
    }

    static void saveTreeToFile(int[][] tree, String filename) throws Exception {
        FileWriter writer = new FileWriter(filename);
        for (int[] node : tree) {
            writer.write(node[0] + "," + node[1] + "," + node[2] + "\n");
        }
        writer.close();
    }

    static void displayLeafNodes(int[][] tree) {
        System.out.print("\nLeaf Nodes:  ");
        for (int[] node : tree) {
            if (node[0] == -1 && node[2] == -1) {
                System.out.print(node[1] + "  ");
            }
        }
        System.out.println();
    }

    static int searchNode(int[][] tree, int value, int currentIndex) {
        if (currentIndex == -1) return -1;
        if (tree[currentIndex][1] == value) return currentIndex;
        return (value < tree[currentIndex][1]) ? searchNode(tree, value, tree[currentIndex][0]) : searchNode(tree, value, tree[currentIndex][2]);
    }

    static void showParentAndChildren(int[][] tree, int value) {
        int nodeIndex = searchNode(tree, value, 0);
        if (nodeIndex == -1) {
            System.out.println("\nValue not found!");
            return;
        }

        int parentIndex = findParentNode(tree, value, 0, -1);

        System.out.println("\nParent  : " + (parentIndex == -1 ? "None (root)" : tree[parentIndex][1]));
        System.out.println("Children: " +
                (tree[nodeIndex][0] != -1 ? tree[tree[nodeIndex][0]][1] : "none") + ", " +
                (tree[nodeIndex][2] != -1 ? tree[tree[nodeIndex][2]][1] : "none"));
    }

    static int findParentNode(int[][] tree, int value, int currentIndex, int parentIndex) {
        if (currentIndex == -1) return -1;
        if (tree[currentIndex][1] == value) return parentIndex;
        return (value < tree[currentIndex][1]) ? findParentNode(tree, value, tree[currentIndex][0], currentIndex) : findParentNode(tree, value, tree[currentIndex][2], currentIndex);
    }

    static void inOrderTraversal(int[][] tree, int currentIndex) {
        if (currentIndex == -1) return;
        inOrderTraversal(tree, tree[currentIndex][0]);
        System.out.print(tree[currentIndex][1] + "  ");
        inOrderTraversal(tree, tree[currentIndex][2]);
    }
}
