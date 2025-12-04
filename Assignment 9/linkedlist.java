import java.util.Scanner;

public class linkedlist {

    public static void main(String[] args) {
        Scanner inputReader = new Scanner(System.in);

        ListNode.headIndex = 1;  
        ListNode[] nodeArray = { 
            new ListNode(65, 3), 
            new ListNode(15, 2), 
            new ListNode(45, 0), 
            new ListNode(72, -1) 
        };

        String userCommand = "";

        while (!userCommand.equalsIgnoreCase("quit")) {

            System.out.println("MENU:");
            System.out.println("\t1. Build a fresh linked list");
            System.out.println("\t2. Insert a new value");
            System.out.println("\t3. Display all values");
            System.out.println("\t4. Quit");
            System.out.print("\nSelect option (1-4): ");

            userCommand = inputReader.nextLine().trim();

            switch (userCommand) {
                case "1":
                    nodeArray = new ListNode[0];
                    ListNode.headIndex = -1;
                    System.out.println("New empty list created.");
                    break;

                case "2":
                    System.out.print("Enter a number: ");
                    String inputVal = inputReader.nextLine().trim();
                    try {
                        float number = Float.parseFloat(inputVal);
                        nodeArray = insertNode(number, nodeArray);
                        System.out.println(number + " inserted.");
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number! Try again.");
                    }
                    break;

                case "3":
                    printList(nodeArray);
                    break;

                case "4":
                case "quit":
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice. Try 1-4.");
            }
        }

        inputReader.close();
    }

    // Prints the entire linked list
    public static void printList(ListNode[] arrayRef) {
        System.out.println("\nStored Linked List:");

        if (arrayRef == null || arrayRef.length == 0 || ListNode.headIndex == -1) {
            System.out.println("<empty list>\n");
            return;
        }

        int current = ListNode.headIndex;
        int loopGuard = 0;

        while (current != -1) {

            if (current < 0 || current >= arrayRef.length) {
                System.out.println("[ERROR] Invalid pointer at index " + current);
                break;
            }

            System.out.println(arrayRef[current].value);
            current = arrayRef[current].next;

            loopGuard++;
            if (loopGuard > arrayRef.length + 5) {
                System.out.println("[ERROR] Infinite loop detected!");
                break;
            }
        }

        System.out.println();
    }


    public static ListNode[] insertNode(float val, ListNode[] arr) {

        int current = ListNode.headIndex;
        int previous = ListNode.headIndex;

        if (arr.length == 0) {
            arr = appendNode(arr, new ListNode(val, -1));
            ListNode.headIndex = 0;
        }
        else if (val < arr[current].value) {
            ListNode.headIndex = arr.length;
            arr = appendNode(arr, new ListNode(val, current));
        }
        else {
            while (current != -1 && arr[current].value <= val) {
                previous = current;
                current = arr[current].next;
            }

            arr[previous].next = arr.length;
            arr = appendNode(arr, new ListNode(val, current));
        }

        return arr;
    }


    public static ListNode[] appendNode(ListNode[] arr, ListNode node) {
        ListNode[] newArr = new ListNode[arr.length + 1];

        for (int i = 0; i < arr.length; i++) {
            newArr[i] = arr[i];
        }

        newArr[newArr.length - 1] = node;

        return newArr;
    }
}

class ListNode {

    static int headIndex;
    float value;
    int next;

    ListNode(float v, int n) {
        value = v;
        next = n;
    }
}
