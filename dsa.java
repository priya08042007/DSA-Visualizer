import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;
import java.util.Queue;
import java.util.LinkedList;


class ColorText {
     static final String RESET = "\u001B[0m";
     

    // Foreground colors
    public static final String BLACK = "\u001B[30m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";
    public static final String WHITE = "\u001B[37m";

    // Bright / high-intensity foreground
    public static final String BRIGHT_RED = "\u001B[91m";
    public static final String BRIGHT_GREEN = "\u001B[92m";
    public static final String BRIGHT_YELLOW = "\u001B[93m";
    public static final String BRIGHT_BLUE = "\u001B[94m";
    public static final String BRIGHT_MAGENTA = "\u001B[95m";
    public static final String BRIGHT_CYAN = "\u001B[96m";

    // Background colors
    public static final String BG_BLACK = "\u001B[40m";
    public static final String BG_RED = "\u001B[41m";
    public static final String BG_GREEN = "\u001B[42m";
    public static final String BG_YELLOW = "\u001B[43m";
    public static final String BG_BLUE = "\u001B[44m";
    public static final String BG_PURPLE = "\u001B[45m";
    public static final String BG_CYAN = "\u001B[46m";
    public static final String BG_WHITE = "\u001B[47m";

    // Simple utilities using foreground only
    public static String red(String text) { return RED + text + RESET; }
    public static String green(String text) { return GREEN + text + RESET; }
    public static String yellow(String text) { return YELLOW + text + RESET; }
    public static String blue(String text) { return BLUE + text + RESET; }
    public static String purple(String text) { return PURPLE + text + RESET; }
    public static String cyan(String text) { return CYAN + text + RESET; }

    // Format with both fg and bg
    public static String format(String text, String fgColor, String bgColor) {
        StringBuilder sb = new StringBuilder();
        if (fgColor != null) sb.append(fgColor);
        if (bgColor != null) sb.append(bgColor);
        sb.append(text);
        sb.append(RESET);
        return sb.toString();
    }
}

// Node class for linked and stack nodes  
class Node {
    Object data;
    Node next;
    Node(Object data) {
        this.data = data;
        this.next = null;
    }
}
class Pause {
    static void pause(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        }
    }
}
// Sorting class: supports several sorting algorithms with visualisation


class Sorting {
    private int[] arr;
    private int arrLength;
    private final Scanner sc = new Scanner(System.in);

    public Sorting(int arrLength, int[] arr) {
        this.arrLength = arrLength;
        this.arr = arr;
    }

    public void sort() {
        Pause.pause(800);
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║              SORTING MODULE            ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("║ 1 – Bubble Sort                        ║");
        System.out.println("║ 2 – Insertion Sort                     ║");
        System.out.println("║ 3 – Selection Sort                     ║");
        System.out.println("║ 4 – Quick Sort                         ║");
        System.out.println("║ 5 – Exit                               ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.print("Enter your choice: ");
        int method = sc.nextInt();
        sc.nextLine();

        switch (method) {
            case 1 -> bubbleSort();
            case 2 -> insertionSort();
            case 3 -> selectionSort();
            case 4 -> quickSort();
            case 5 -> System.out.println("\n► Exiting Sorting module. Returning to main menu.\n");
            default -> System.out.println("⚠ Invalid option. Please try again.");
        }
    }

    private void bubbleSort() {
        displayArray("Initial Array");
        System.out.println("\n── Bubble Sort Visualization ──");
        for (int i = 0; i < arrLength - 1; i++) {
            boolean swapped = false;
            System.out.println("\nPass " + (i + 1) + ":");
            for (int j = 0; j < arrLength - i - 1; j++) {
                System.out.print("Comparing " + arr[j] + " and " + arr[j + 1] + " … ");
                Pause.pause(1500);
                if (arr[j] > arr[j + 1]) {
                    System.out.print("→ swapping");
                    int tmp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = tmp;
                    swapped = true;
                } else {
                    System.out.print("no swap");
                }
                System.out.println();
                displayArray("After comparison");
            }
            if (!swapped) {
                System.out.println("No swaps occurred → array sorted early.");
                break;
            }
        }
        System.out.println("\n✔ Sorting complete.");
        displayArray("Final Sorted Array");
    }

    private void insertionSort() {
        displayArray("Initial Array");
        System.out.println("\n── Insertion Sort Visualization ──");
        for (int i = 1; i < arrLength; i++) {
            int key = arr[i];
            System.out.println("\nPicked key = " + key + " (index " + i + ")");
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                System.out.println("  " + arr[j] + " > " + key + " → shifting " + arr[j]);
                arr[j + 1] = arr[j];
                j--;
                Pause.pause(1000);
                displayArray("During shifting");
            }
            arr[j + 1] = key;
            System.out.println("Placed key " + key + " at index " + (j + 1));
            displayArray("After placing key");
        }
        System.out.println("\n✔ Sorting complete.");
        displayArray("Final Sorted Array");
    }

    private void selectionSort() {
        displayArray("Initial Array");
        System.out.println("\n── Selection Sort Visualization ──");
        for (int i = 0; i < arrLength - 1; i++) {
            int minIdx = i;
            System.out.println("\nIteration " + (i + 1) + ": finding minimum from index " + i);
            for (int j = i + 1; j < arrLength; j++) {
                System.out.print("  Comparing " + arr[j] + " with current min " + arr[minIdx] + " … ");
                Pause.pause(1000);
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                    System.out.println("→ new minimum found at index " + j);
                } else {
                    System.out.println("no change");
                }
            }
            if (minIdx != i) {
                System.out.println("Swapping " + arr[i] + " and " + arr[minIdx]);
                int tmp = arr[i];
                arr[i] = arr[minIdx];
                arr[minIdx] = tmp;
            } else {
                System.out.println(arr[i] + " already minimum in this iteration.");
            }
            displayArray("After iteration " + (i + 1));
        }
        System.out.println("\n✔ Sorting complete.");
        displayArray("Final Sorted Array");
    }

    private void quickSort() {
        displayArray("Initial Array");
        System.out.println("\n── Quick Sort Visualization ──");
        quickSortHelper(0, arrLength - 1);
        System.out.println("\n✔ Sorting complete.");
        displayArray("Final Sorted Array");
    }

    private void quickSortHelper(int low, int high) {
        if (low < high) {
            int pivotIndex = partition(low, high);
            displayArray("After partition (pivot index " + pivotIndex + ")");
            quickSortHelper(low, pivotIndex - 1);
            quickSortHelper(pivotIndex + 1, high);
        }
    }

    private int partition(int low, int high) {
        int pivot = arr[high];
        System.out.println("\nChoosing pivot = " + pivot + " (index " + high + ")");
        Pause.pause(1000);
        int i = low - 1;
        for (int j = low; j < high; j++) {
            System.out.print("  Comparing " + arr[j] + " with pivot " + pivot + " … ");
            Pause.pause(1000);
            if (arr[j] < pivot) {
                i++;
                System.out.println("→ swapping " + arr[i] + " and " + arr[j]);
                int tmp = arr[i];
                arr[i] = arr[j];
                arr[j] = tmp;
            } else {
                System.out.println("no swap");
            }
            displayArray("Inside partition");
        }
        System.out.println("Placing pivot in correct position → swapping " + arr[i + 1] + " and " + arr[high]);
        int tmp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = tmp;
        return i + 1;
    }

    private void displayArray(String header) {
        System.out.print("\n" + header + ": [ ");
        for (int v : arr) {
            System.out.print(v + " ");
        }
        System.out.println("]");
    }
}

// ────────────────────────────────────────────────────────────────
// SEARCH MODULE
// ────────────────────────────────────────────────────────────────

class Search {
    int arrLength;
    int[] arr;
    private final Scanner sc = new Scanner(System.in);

    Search(int arrLength, int[] arr) {
        this.arrLength = arrLength;
        this.arr = arr;
    }

    void search() {
        Pause.pause(800);
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║              SEARCH MODULE             ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("║ 1 – Linear Search                     ║");
        System.out.println("║ 2 – Binary Search                     ║");
        System.out.println("║ 3 – Exit                              ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.print("Enter your choice: ");
        int method = sc.nextInt();
        sc.nextLine();

        switch (method) {
            case 1 -> linearSearch();
            case 2 -> binarySearch();
            case 3 -> System.out.println("\n► Exiting Search module. Returning to main menu.\n");
            default -> System.out.println("⚠ Invalid option. Please try again.");
        }
    }

    private void linearSearch() {
        displayArray("Initial Array");
        System.out.print("Enter the element to search: ");
        int target = sc.nextInt();
        System.out.println("\n── Linear Search Visualization ──");
        boolean found = false;
        for (int i = 0; i < arrLength; i++) {
            System.out.println("Checking index " + i + " : value " + arr[i]);
            Pause.pause(1000);
            if (arr[i] == target) {
                System.out.println("✔ Element found at index " + i);
                found = true;
                break;
            }
        }
        if (!found) System.out.println("❌ Element not found in the array");
    }

    private void binarySearch() {
        System.out.println("\nSorting the array for binary search...");
        bubbleSortSimple();
        displayArray("Sorted Array");

        System.out.print("Enter the element to search: ");
        int target = sc.nextInt();
        System.out.println("\n── Binary Search Visualization ──");

        boolean found = false;
        int left = 0, right = arrLength - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            System.out.println("Range: [" + left + ", " + right + "]");
            System.out.println("Mid index: " + mid + " → value " + arr[mid]);
            Pause.pause(1000);

            if (arr[mid] == target) {
                System.out.println("✔ Element found at index " + mid);
                found = true;
                break;
            } else if (arr[mid] < target) {
                System.out.println("Target > mid → searching right half.");
                left = mid + 1;
            } else {
                System.out.println("Target < mid → searching left half.");
                right = mid - 1;
            }
        }
        if (!found) System.out.println("❌ Element not found in the array");
    }

    private void bubbleSortSimple() {
        for (int i = 0; i < arrLength - 1; i++) {
            for (int j = 0; j < arrLength - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int tmp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = tmp;
                }
            }
        }
    }

    private void displayArray(String header) {
        System.out.print("\n" + header + ": [ ");
        for (int v : arr) {
            System.out.print(v + " ");
        }
        System.out.println("]");
    }
}

// LinkedList class: visualised insert and display operations
// LinkedList class: visualised insert and display operations


class LinkedListDS {
    private Node head;
    private int size = 0;
    private final Scanner sc = new Scanner(System.in);

    void listOperations() {
        int choice;
        do {
            Pause.pause(1000);
            System.out.println(ColorText.BRIGHT_CYAN + "╔══════════════════════════════╗");
            System.out.println("║   LINKED LIST OPERATIONS     ║");
            System.out.println("╠══════════════════════════════╣");
            System.out.println("║ 1 – Insert at End            ║");
            System.out.println("║ 2 – Insert at Beginning      ║");
            System.out.println("║ 3 – Insert at Position       ║");
            System.out.println("║ 4 – Display List             ║");
            System.out.println("║ 5 – Delete from Beginning    ║");
            System.out.println("║ 6 – Delete from End          ║");
            System.out.println("║ 7 – Delete from Position     ║");
            System.out.println("║ 8 – Exit                     ║");
            System.out.println("╚══════════════════════════════╝" + ColorText.RESET);
            System.out.print(ColorText.YELLOW + "Enter your choice: " + ColorText.RESET);
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> insertAtEnd();
                case 2 -> insertAtBeginning();
                case 3 -> insertAtPosition();
                case 4 -> displayList("Current List");
                case 5 -> deleteFromBeginning();
                case 6 -> deleteFromEnd();
                case 7 -> deleteFromPosition();
                case 8 -> System.out.println(ColorText.PURPLE + "\n► Exiting LinkedList module. Returning to main menu.\n" + ColorText.RESET);
                default -> System.out.println(ColorText.RED + "⚠ Invalid option. Please try again." + ColorText.RESET);
            }
        } while (choice != 8);
    }

    private void insertAtEnd() {
        displayList("Before Insert at End");
        System.out.print(ColorText.YELLOW + "Enter data to insert at the end: " + ColorText.RESET);
        int data = sc.nextInt();
        sc.nextLine();

        System.out.println(ColorText.BLUE + "→ Creating new node with data: " + data + ColorText.RESET);
        Pause.pause(1000);

        Node newNode = new Node(data);
        if (head == null) {
            System.out.println(ColorText.CYAN + "→ List is empty. Setting new node as head." + ColorText.RESET);
            head = newNode;
        } else {
            System.out.println(ColorText.PURPLE + "→ Traversing to the end of the list..." + ColorText.RESET);
            Node current = head;
            while (current.next != null) {
                System.out.println("   Visiting node with data: " + current.data);
                Pause.pause(1000);
                current = current.next;
            }
            current.next = newNode;
            System.out.println(ColorText.BLUE + "→ Inserted new node after node with data: " + current.data + ColorText.RESET);
        }

        size++;
        System.out.println(ColorText.GREEN + "✔ Inserted " + data + " into the linked list." + ColorText.RESET);
        displayList("After Insert at End");
    }

    private void insertAtBeginning() {
        displayList("Before Insert at Beginning");
        System.out.print(ColorText.YELLOW + "Enter data to insert at the beginning: " + ColorText.RESET);
        int data = sc.nextInt();
        sc.nextLine();

        System.out.println(ColorText.BLUE + "→ Creating new node with data: " + data + ColorText.RESET);
        Pause.pause(1000);

        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
        size++;
        System.out.println(ColorText.GREEN + "✔ Inserted " + data + " at the beginning successfully." + ColorText.RESET);
        displayList("After Insert at Beginning");
    }

    private void insertAtPosition() {
        displayList("Before Insert at Position");
        System.out.print(ColorText.YELLOW + "Enter position to insert (1 to " + (size + 1) + "): " + ColorText.RESET);
        int position = sc.nextInt();
        sc.nextLine();

        if (position < 1 || position > size + 1) {
            System.out.println(ColorText.RED + "❌ Invalid position! Please enter between 1 and " + (size + 1) + ColorText.RESET);
            return;
        }

        System.out.print(ColorText.YELLOW + "Enter data to insert at position " + position + ": " + ColorText.RESET);
        int data = sc.nextInt();
        sc.nextLine();

        System.out.println(ColorText.BLUE + "→ Creating new node with data: " + data + ColorText.RESET);
        Pause.pause(1000);
        Node newNode = new Node(data);

        if (position == 1) {
            System.out.println(ColorText.CYAN + "→ Position 1 detected. Inserting at beginning..." + ColorText.RESET);
            newNode.next = head;
            head = newNode;
        } else {
            System.out.println(ColorText.PURPLE + "→ Traversing to position " + position + "..." + ColorText.RESET);
            Node current = head;
            for (int i = 1; i < position - 1; i++) {
                System.out.println("   Visiting node with data: " + current.data);
                Pause.pause(1000);
                current = current.next;
            }
            newNode.next = current.next;
            current.next = newNode;
            System.out.println(ColorText.BLUE + "→ Inserted node with data " + data + " after node with data: " + current.data + ColorText.RESET);
        }

        size++;
        System.out.println(ColorText.GREEN + "✔ Inserted " + data + " at position " + position + " successfully." + ColorText.RESET);
        displayList("After Insert at Position");
    }

    private void displayList(String header) {
        System.out.println(ColorText.BRIGHT_YELLOW + "\n── " + header + " (size = " + size + ") ──" + ColorText.RESET);
        if (head == null) {
            System.out.println(ColorText.RED + "[ The list is empty ]" + ColorText.RESET);
        } else {
            System.out.print(ColorText.CYAN + "Head -> " + ColorText.RESET);
            Node current = head;
            while (current != null) {
                System.out.print(ColorText.BRIGHT_BLUE + current.data + ColorText.RESET + " -> ");
                Pause.pause(700);
                current = current.next;
            }
            System.out.println(ColorText.CYAN + "null" + ColorText.RESET);
        }
        System.out.println(ColorText.BRIGHT_CYAN + "-----------------------------\n" + ColorText.RESET);
    }

    private void deleteFromBeginning() {
        displayList("Before Delete from Beginning");
        if (head == null) {
            System.out.println(ColorText.RED + "❌ List is empty. Nothing to delete." + ColorText.RESET);
            return;
        }
        System.out.println(ColorText.BLUE + "→ Deleting node from beginning..." + ColorText.RESET);
        Pause.pause(1000);
        System.out.println(ColorText.YELLOW + "→ Node to delete: " + head.data + ColorText.RESET);
        head = head.next;
        size--;
        System.out.println(ColorText.GREEN + "✔ Deleted node from beginning successfully." + ColorText.RESET);
        displayList("After Delete from Beginning");
    }

    private void deleteFromEnd() {
        displayList("Before Delete from End");
        if (head == null) {
            System.out.println(ColorText.RED + "❌ List is empty. Nothing to delete." + ColorText.RESET);
            return;
        }
        System.out.println(ColorText.BLUE + "→ Deleting node from end..." + ColorText.RESET);
        Pause.pause(1000);

        if (head.next == null) {
            System.out.println(ColorText.YELLOW + "→ Only one node. Deleting head node: " + head.data + ColorText.RESET);
            head = null;
        } else {
            Node current = head;
            Node prev = null;
            while (current.next != null) {
                System.out.println("   Visiting node with data: " + current.data);
                Pause.pause(700);
                prev = current;
                current = current.next;
            }
            System.out.println(ColorText.YELLOW + "→ Node to delete: " + current.data + ColorText.RESET);
            prev.next = null;
        }
        size--;
        System.out.println(ColorText.GREEN + "✔ Deleted node from end successfully." + ColorText.RESET);
        displayList("After Delete from End");
    }

    private void deleteFromPosition() {
        displayList("Before Delete from Position");
        if (head == null) {
            System.out.println(ColorText.RED + "❌ List is empty. Nothing to delete." + ColorText.RESET);
            return;
        }

        System.out.print(ColorText.YELLOW + "Enter position to delete (1 to " + size + "): " + ColorText.RESET);
        int position = sc.nextInt();
        sc.nextLine();

        if (position < 1 || position > size) {
            System.out.println(ColorText.RED + "❌ Invalid position! Please enter between 1 and " + size + ColorText.RESET);
            return;
        }

        System.out.println(ColorText.BLUE + "→ Deleting node at position " + position + "..." + ColorText.RESET);
        Pause.pause(1000);

        if (position == 1) {
            System.out.println(ColorText.CYAN + "→ Position 1 detected. Deleting head node: " + head.data + ColorText.RESET);
            head = head.next;
        } else {
            Node current = head, prev = null;
            System.out.println(ColorText.PURPLE + "→ Traversing to position " + position + "..." + ColorText.RESET);
            for (int i = 1; i < position; i++) {
                System.out.println("   Visiting node with data: " + current.data);
                Pause.pause(700);
                prev = current;
                current = current.next;
            }
            System.out.println(ColorText.YELLOW + "→ Node to delete: " + current.data + ColorText.RESET);
            prev.next = current.next;
        }

        size--;
        System.out.println(ColorText.GREEN + "✔ Deleted node at position " + position + " successfully." + ColorText.RESET);
        displayList("After Delete from Position");
    }

    public boolean isEmpty() {
        return size == 0;
    }
}


class DoublyLinkedListDS {
    private DNode head, tail;
    private int size = 0;
    private final Scanner sc = new Scanner(System.in);

    private static class DNode {
        int data;
        DNode next, prev;
        DNode(int data) { this.data = data; }
    }

    // Main menu for DLL operations
    void listOperations() {
        int choice;
        do {
            Pause.pause(1000);
            System.out.println(ColorText.BRIGHT_CYAN + "╔════════════════════════════════════╗");
            System.out.println("║     DOUBLY LINKED LIST OPERATIONS  ║");
            System.out.println("╠════════════════════════════════════╣");
            System.out.println("║ 1 – Insert at End                  ║");
            System.out.println("║ 2 – Insert at Beginning            ║");
            System.out.println("║ 3 – Insert at Position             ║");
            System.out.println("║ 4 – Display List (Forward)         ║");
            System.out.println("║ 5 – Delete from Beginning          ║");
            System.out.println("║ 6 – Delete from End                ║");
            System.out.println("║ 7 – Delete from Position           ║");
            System.out.println("║ 8 – Exit                           ║");
            System.out.println("╚════════════════════════════════════╝" + ColorText.RESET);
            System.out.print(ColorText.YELLOW + "Enter your choice: " + ColorText.RESET);
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> insertAtEnd();
                case 2 -> insertAtBeginning();
                case 3 -> insertAtPosition();
                case 4 -> displayForward();
                case 5 -> deleteFromBeginning();
                case 6 -> deleteFromEnd();
                case 7 -> deleteFromPosition();
                case 8 -> System.out.println(ColorText.PURPLE + "\n► Exiting Doubly Linked List module. Returning to main menu.\n" + ColorText.RESET);
                default -> System.out.println(ColorText.RED + "⚠ Invalid option. Please try again." + ColorText.RESET);
            }
        } while (choice != 8);
    }

    private void insertAtEnd() {
        displayForward("Before Insert at End");
        System.out.print(ColorText.YELLOW + "Enter data to insert at the end: " + ColorText.RESET);
        int data = sc.nextInt();
        sc.nextLine();
        System.out.println(ColorText.BLUE + "→ Creating new node with data: " + data + ColorText.RESET);
        Pause.pause(500);

        DNode newNode = new DNode(data);
        if (head == null) {
            System.out.println(ColorText.CYAN + "→ List is empty. Setting new node as head and tail." + ColorText.RESET);
            head = tail = newNode;
        } else {
            System.out.println(ColorText.PURPLE + "→ Linking new node after tail node: " + tail.data + ColorText.RESET);
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
        System.out.println(ColorText.GREEN + "✔ Inserted " + data + " at the end successfully." + ColorText.RESET);
        displayForward("After Insert at End");
    }

    private void insertAtBeginning() {
        displayForward("Before Insert at Beginning");
        System.out.print(ColorText.YELLOW + "Enter data to insert at the beginning: " + ColorText.RESET);
        int data = sc.nextInt();
        sc.nextLine();

        System.out.println(ColorText.BLUE + "→ Creating new node with data: " + data + ColorText.RESET);
        Pause.pause(500);
        DNode newNode = new DNode(data);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        size++;
        System.out.println(ColorText.GREEN + "✔ Inserted " + data + " at the beginning successfully." + ColorText.RESET);
        displayForward("After Insert at Beginning");
    }

    private void insertAtPosition() {
        displayForward("Before Insert at Position");
        System.out.print(ColorText.YELLOW + "Enter position to insert (1 to " + (size + 1) + "): " + ColorText.RESET);
        int position = sc.nextInt();
        sc.nextLine();
        if (position < 1 || position > size + 1) {
            System.out.println(ColorText.RED + "❌ Invalid position! Please enter between 1 and " + (size + 1) + ColorText.RESET);
            return;
        }

        System.out.print(ColorText.YELLOW + "Enter data to insert at position " + position + ": " + ColorText.RESET);
        int data = sc.nextInt();
        sc.nextLine();

        System.out.println(ColorText.BLUE + "→ Creating new node with data: " + data + ColorText.RESET);
        Pause.pause(500);

        DNode newNode = new DNode(data);
        if (position == 1) {
            insertAtBeginning();
        } else if (position == size + 1) {
            insertAtEnd();
        } else {
            DNode current = head;
            System.out.println(ColorText.PURPLE + "→ Traversing to position " + position + "..." + ColorText.RESET);
            for (int i = 1; i < position - 1; i++) {
                System.out.println("   Visiting node with data: " + current.data);
                Pause.pause(500);
                current = current.next;
            }
            newNode.next = current.next;
            newNode.prev = current;
            current.next.prev = newNode;
            current.next = newNode;
            size++;
            System.out.println(ColorText.GREEN + "✔ Inserted " + data + " at position " + position + " successfully." + ColorText.RESET);
            displayForward("After Insert at Position");
        }
    }

    private void deleteFromBeginning() {
        displayForward("Before Delete from Beginning");
        if (head == null) {
            System.out.println(ColorText.RED + "❌ List is empty. Nothing to delete." + ColorText.RESET);
            return;
        }
        System.out.println(ColorText.BLUE + "→ Deleting node from beginning..." + ColorText.RESET);
        Pause.pause(500);
        System.out.println(ColorText.YELLOW + "→ Node to delete: " + head.data + ColorText.RESET);
        if (head.next == null) {
            head = tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }
        size--;
        System.out.println(ColorText.GREEN + "✔ Deleted node from beginning successfully." + ColorText.RESET);
        displayForward("After Delete from Beginning");
    }

    private void deleteFromEnd() {
        displayForward("Before Delete from End");
        if (head == null) {
            System.out.println(ColorText.RED + "❌ List is empty. Nothing to delete." + ColorText.RESET);
            return;
        }
        System.out.println(ColorText.BLUE + "→ Deleting node from end..." + ColorText.RESET);
        Pause.pause(500);
        System.out.println(ColorText.YELLOW + "→ Node to delete: " + tail.data + ColorText.RESET);

        if (head == tail) {
            head = tail = null;
        } else {
            tail = tail.prev;
            tail.next = null;
        }
        size--;
        System.out.println(ColorText.GREEN + "✔ Deleted node from end successfully." + ColorText.RESET);
        displayForward("After Delete from End");
    }

    private void deleteFromPosition() {
        displayForward("Before Delete from Position");
        if (head == null) {
            System.out.println(ColorText.RED + "❌ List is empty. Nothing to delete." + ColorText.RESET);
            return;
        }
        System.out.print(ColorText.YELLOW + "Enter position to delete (1 to " + size + "): " + ColorText.RESET);
        int position = sc.nextInt();
        sc.nextLine();

        if (position < 1 || position > size) {
            System.out.println(ColorText.RED + "❌ Invalid position! Please enter between 1 and " + size + ColorText.RESET);
            return;
        }

        System.out.println(ColorText.BLUE + "→ Deleting node at position " + position + "..." + ColorText.RESET);
        Pause.pause(500);

        if (position == 1) {
            deleteFromBeginning();
        } else if (position == size) {
            deleteFromEnd();
        } else {
            DNode current = head;
            System.out.println(ColorText.PURPLE + "→ Traversing to position " + position + "..." + ColorText.RESET);
            for (int i = 1; i < position; i++) {
                System.out.println("   Visiting node with data: " + current.data);
                Pause.pause(500);
                current = current.next;
            }
            System.out.println(ColorText.YELLOW + "→ Node to delete: " + current.data + ColorText.RESET);
            current.prev.next = current.next;
            current.next.prev = current.prev;
            size--;
            System.out.println(ColorText.GREEN + "✔ Deleted node at position " + position + " successfully." + ColorText.RESET);
            displayForward("After Delete from Position");
        }
    }

    private void displayForward() {
        displayForward("Current List (Forward)");
    }

    private void displayForward(String header) {
        System.out.println(ColorText.BRIGHT_YELLOW + "\n── " + header + " (size = " + size + ") ──" + ColorText.RESET);
        if (head == null) {
            System.out.println(ColorText.RED + "[ The list is empty ]" + ColorText.RESET);
        } else {
            System.out.println(ColorText.CYAN + "Head" + ColorText.RESET);
            System.out.println(ColorText.CYAN + "| " + ColorText.RESET);
            DNode current = head;
            while (current != null) {
                System.out.print(ColorText.BRIGHT_BLUE + current.data + ColorText.RESET + " ⇄ ");
                Pause.pause(400);
                current = current.next;
            }
            System.out.println(ColorText.CYAN + "Tail" + ColorText.RESET);
        }
        System.out.println(ColorText.BRIGHT_CYAN + "-----------------------------\n" + ColorText.RESET);
    }
}

// Stack class: visualised push, pop, peek, display operations
class StackDS {
    private Node top;
    private int size = 0;
    private final Scanner sc = new Scanner(System.in);

    void stOperations() {
        int choice;
        do {
            Pause.pause(800);
            System.out.println(ColorText.cyan("\n=== STACK OPERATIONS MENU ==="));
            System.out.println(ColorText.blue("1. Push an element"));
            System.out.println(ColorText.blue("2. Pop an element"));
            System.out.println(ColorText.blue("3. Peek at top"));
            System.out.println(ColorText.blue("4. Display stack"));
            System.out.println(ColorText.red("5. Exit stack module"));
            System.out.print(ColorText.yellow("Enter your choice: "));
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> push();
                case 2 -> pop();
                case 3 -> peek();
                case 4 -> displayStack("Current Stack");
                case 5 -> System.out.println(ColorText.purple("► Exiting Stack module. Returning to main menu."));
                default -> System.out.println(ColorText.red("⚠ Invalid choice. Try again."));
            }
        } while (choice != 5);
    }

    private void push() {
        displayStack("Before Push");
        System.out.print(ColorText.yellow("Enter the element to push: "));
        String input = sc.nextLine();
        Object value = input;
        System.out.println(ColorText.cyan("→ Creating new node with data: ") + ColorText.green(String.valueOf(value)));
        Pause.pause(500);

        Node newNode = new Node(value);
        newNode.next = top;
        top = newNode;
        size++;
        System.out.println(ColorText.green("✔ Pushed: " + value));
        displayStack("After Push");
    }

    private void pop() {
        displayStack("Before Pop");
        if (top == null) {
            System.out.println(ColorText.red("❌ Stack is empty. Cannot pop."));
        } else {
            System.out.println(ColorText.yellow("Popping top element: ") + ColorText.red(String.valueOf(top.data)));
            Pause.pause(500);
            top = top.next;
            size--;
            System.out.println(ColorText.green("✔ Pop successful."));
            displayStack("After Pop");
        }
    }

    private void peek() {
        System.out.println(ColorText.cyan("\n► Peeking at top..."));
        Pause.pause(300);
        if (top == null) {
            System.out.println(ColorText.red("Stack is empty. Nothing to peek."));
        } else {
            System.out.println(ColorText.green("Top element is: " + top.data));
        }
    }

    private void displayStack(String header) {
        System.out.println(ColorText.blue("\n--- " + header + " (size = " + size + ") ---"));
        if (top == null) {
            System.out.println(ColorText.red("[ Empty Stack ]"));
        } else {
            System.out.println(ColorText.yellow("Top →"));
            Node current = top;
            while (current != null) {
                System.out.println(ColorText.green("     | " + current.data + " |"));
                System.out.println(ColorText.yellow("     v"));
                current = current.next;
                Pause.pause(400);
            }
            System.out.println(ColorText.blue("     null"));
        }
        System.out.println(ColorText.cyan("-----------------------------\n"));
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int size() {
        return size;
    }
}
class QueueDS {
    private Node front;
    private Node rear;
    private int size = 0;
    private final Scanner sc = new Scanner(System.in);

    public QueueDS() {
        this.front = null;
        this.rear = null;
    }

    public void queueOperations() {
        int choice;
        do {
            Pause.pause(800);
            System.out.println(ColorText.cyan("╔══════════════════════════════╗"));
            System.out.println(ColorText.cyan("║       QUEUE OPERATIONS       ║"));
            System.out.println(ColorText.cyan("╠══════════════════════════════╣"));
            System.out.println(ColorText.blue("║ 1 – Enqueue an element       ║"));
            System.out.println(ColorText.blue("║ 2 – Dequeue an element       ║"));
            System.out.println(ColorText.blue("║ 3 – Peek at front element    ║"));
            System.out.println(ColorText.blue("║ 4 – Display the queue        ║"));
            System.out.println(ColorText.red(" ║ 5 – Exit queue module        ║"));
            System.out.println(ColorText.cyan("╚══════════════════════════════╝"));
            System.out.print(ColorText.yellow("Enter your choice (1-5): "));
            choice = sc.nextInt();
            sc.nextLine(); // consume newline
            switch (choice) {
                case 1 -> enqueue();
                case 2 -> dequeue();
                case 3 -> peek();
                case 4 -> displayQueue("Current Queue");
                case 5 -> System.out.println(ColorText.purple("\n► Exiting Queue module. Returning to main menu.\n"));
                default -> System.out.println(ColorText.red("⚠ Invalid option. Please try again."));
            }
        } while (choice != 5);
    }

    public void enqueue() {
        displayQueue("Before Enqueue");
        System.out.print(ColorText.yellow("Enter the element to enqueue: "));
        String input = sc.nextLine();
        Object value = input;
        System.out.println(ColorText.cyan("→ Creating new node with data: ") + ColorText.green(String.valueOf(value)));
        Pause.pause(500);

        Node newNode = new Node(value);
        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
        System.out.println(ColorText.green("✔ Enqueued: " + value));
        displayQueue("After Enqueue");
    }

    public void dequeue() {
        displayQueue("Before Dequeue");
        if (front == null) {
            System.out.println(ColorText.red("❌ Queue is empty. Cannot dequeue."));
            return;
        }
        System.out.println(ColorText.yellow("Dequeuing element: ") + ColorText.red(String.valueOf(front.data)));
        Pause.pause(500);
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
        System.out.println(ColorText.green("✔ Dequeue successful."));
        displayQueue("After Dequeue");
    }

    public void peek() {
        displayQueue("Before Peek");
        System.out.println(ColorText.cyan("\n► Peeking at front..."));
        Pause.pause(300);
        if (front == null) {
            System.out.println(ColorText.red("Queue is empty. Nothing to peek."));
        } else {
            System.out.println(ColorText.green("Front element is: " + front.data));
        }
    }

    public void displayQueue(String header) {
        System.out.println(ColorText.blue("\n── " + header + " (size = " + size + ") ──"));
        if (front == null) {
            System.out.println(ColorText.red("[ Empty Queue ]"));
        } else {
            System.out.print(ColorText.yellow("Front → "));
            Node current = front;
            while (current != null) {
                System.out.print(ColorText.green("| " + current.data + " | "));
                current = current.next;
            }
            System.out.println(ColorText.yellow("← Rear"));
        }
        System.out.println(ColorText.cyan("-----------------------------\n"));
    }

    public boolean isEmpty() {
        return front == null;
    }

    public int size() {
        return size;
    }
}

class NodeDeque {
    NodeDeque next;
    NodeDeque prev;
    Object data;
    NodeDeque() {}
    NodeDeque(Object data) {
        this.next = null;
        this.prev = null;
        this.data = data;
    }
}
class DequeueProgram {
    private NodeDeque front;
    private NodeDeque rear;
    private int size = 0;
    private final Scanner sc = new Scanner(System.in);

    public void dequeOperations() {
        int choice;
        do {
            Pause.pause(500);
            System.out.println(ColorText.cyan("╔══════════════════════════════╗"));
            System.out.println(ColorText.cyan("║        DEQUE OPERATIONS      ║"));
            System.out.println(ColorText.cyan("╠══════════════════════════════╣"));
            System.out.println(ColorText.blue("║ 1 – Insert at Front          ║"));
            System.out.println(ColorText.blue("║ 2 – Insert at Rear           ║"));
            System.out.println(ColorText.blue("║ 3 – Delete from Front        ║"));
            System.out.println(ColorText.blue("║ 4 – Delete from Rear         ║"));
            System.out.println(ColorText.blue("║ 5 – Display Deque            ║"));
            System.out.println(ColorText.red("║ 6 – Exit                     ║"));
            System.out.println(ColorText.cyan("╚══════════════════════════════╝"));
            System.out.print(ColorText.yellow("Enter your choice: "));

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> insertFront();
                case 2 -> insertRear();
                case 3 -> deleteFront();
                case 4 -> deleteRear();
                case 5 -> displayDeque();
                case 6 -> System.out.println(ColorText.purple("Exiting Deque..."));
                default -> System.out.println(ColorText.red("Invalid option. Try again!"));
            }
        } while (choice != 6);
    }

    private void insertFront() {
        displayDeque();
        System.out.print(ColorText.yellow("Enter element to insert at front: "));
        String input = sc.nextLine();
        NodeDeque newNode = new NodeDeque(input);

        System.out.println(ColorText.cyan("Creating new node with data: ") + input);
        Pause.pause(1000);

        if (front == null) {
            front = rear = newNode;
        } else {
            newNode.next = front;
            front.prev = newNode;
            front = newNode;
        }
        size++;
        System.out.println(ColorText.green("Inserted " + input + " at front."));
        displayDeque();
    }

    private void insertRear() {
        displayDeque();
        System.out.print(ColorText.yellow("Enter element to insert at rear: "));
        String input = sc.nextLine();
        NodeDeque newNode = new NodeDeque(input);

        System.out.println(ColorText.cyan("Creating new node with data: ") + input);
        Pause.pause(1000);

        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            newNode.prev = rear;
            rear = newNode;
        }
        size++;
        System.out.println(ColorText.green("Inserted " + input + " at rear."));
        displayDeque();
    }

    private void deleteFront() {
        displayDeque();
        if (front == null) {
            System.out.println(ColorText.red("Deque is empty. Cannot delete from front."));
            return;
        }
        System.out.println(ColorText.yellow("Deleting element from front: ") + ColorText.red((String)front.data));
        Pause.pause(1000);
        front = front.next;

        if (front != null) front.prev = null;
        else rear = null;

        size--;
        System.out.println(ColorText.green("Deletion from front successful."));
        displayDeque();
    }

    private void deleteRear() {
        displayDeque();
        if (rear == null) {
            System.out.println(ColorText.red("Deque is empty. Cannot delete from rear."));
            return;
        }
        System.out.println(ColorText.yellow("Deleting element from rear: ") + ColorText.red((String)rear.data));
        Pause.pause(1000);
        rear = rear.prev;

        if (rear != null) rear.next = null;
        else front = null;

        size--;
        System.out.println(ColorText.green("Deletion from rear successful."));
        displayDeque();
    }

    private void displayDeque() {
        System.out.println("\n" + ColorText.cyan("--- Current Deque (size = " + size + ") ---"));
        if (front == null) {
            System.out.println(ColorText.red("[ Empty Deque ]"));
        } else {
            System.out.print(ColorText.yellow("Front ->  "));
            NodeDeque current = front;
            while (current != null) {
                System.out.print(ColorText.green(current.data + " "));
                Pause.pause(500);
                current = current.next;
            }
            System.out.println(ColorText.yellow(" <-  Rear"));
        }
        System.out.println(ColorText.cyan("------------------------------------\n"));
    }

    public int size() { return size; }
}

class TreeNode {
    int data;
    TreeNode left, right;

    TreeNode(int item) {
        data = item;
        left = right = null;
    }
}

class BSTTreeDS {
    private TreeNode root;
    private final Scanner sc = new Scanner(System.in);

    public BSTTreeDS() {
        root = null;
    }

    private void visualize(String message) {
        System.out.println(ColorText.blue("\n" + message));
        Pause.pause(800);
        printTreeWithEdges();
        System.out.println();
    }

    public void treeOperations() {
        int choice;
        do {
            Pause.pause(500);
            System.out.println(ColorText.cyan("╔══════════════════════════════╗"));
            System.out.println(ColorText.cyan("║   BINARY SEARCH TREE MENU    ║"));
            System.out.println(ColorText.cyan("╠══════════════════════════════╣"));
            System.out.println(ColorText.blue("║ 1 – Insert an element        ║"));
            System.out.println(ColorText.blue("║ 2 – Display the BST          ║"));
            System.out.println(ColorText.blue("║ 3 – Delete an element in BST ║"));
            System.out.println(ColorText.blue("║ 4 – Display BST by traversal ║"));
            System.out.println(ColorText.red(" ║ 5  – Exit BST module         ║"));
            System.out.println(ColorText.cyan("╚══════════════════════════════╝"));
            System.out.print(ColorText.yellow("Enter your choice (1-5): "));
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1 -> insert();
                case 2 -> {
                    System.out.println(ColorText.green("\nCurrent Binary Search Tree structure:"));
                    printTreeWithEdges();
                }
                case 3 -> delete();
                case 4 -> traversalMenu();
                case 5 -> System.out.println(ColorText.purple("\n► Exiting BST module."));
                default -> System.out.println(ColorText.red("⚠ Invalid option. Please try again."));
            }
        } while (choice != 5);
    }

    private void traversalMenu() {
        System.out.println(ColorText.yellow("\n=== Tree Traversal Options ==="));
        System.out.println(ColorText.blue("1. Inorder (Left-Root-Right)"));
        System.out.println(ColorText.blue("2. Preorder (Root-Left-Right)"));
        System.out.println(ColorText.blue("3. Postorder (Left-Right-Root)"));
        System.out.print(ColorText.yellow("Choose traversal type (1-3): "));
        int choice = sc.nextInt();
        System.out.println();
        switch (choice) {
            case 1 -> inorderTraversal(root);
            case 2 -> preorderTraversal(root);
            case 3 -> postorderTraversal(root);
            default -> System.out.println(ColorText.red("Invalid choice!"));
        }
        System.out.println(ColorText.green("\nFinal tree structure:"));
        printTreeWithEdges();
    }

    private void inorderTraversal(TreeNode node) {
        if (node != null) {
            inorderTraversal(node.left);
            visualize("Visiting node: " + node.data + " (Inorder)");
            inorderTraversal(node.right);
        }
    }

    private void preorderTraversal(TreeNode node) {
        if (node != null) {
            visualize("Visiting node: " + node.data + " (Preorder)");
            preorderTraversal(node.left);
            preorderTraversal(node.right);
        }
    }

    private void postorderTraversal(TreeNode node) {
        if (node != null) {
            postorderTraversal(node.left);
            postorderTraversal(node.right);
            visualize("Visiting node: " + node.data + " (Postorder)");
        }
    }

    public void insert() {
        System.out.print(ColorText.yellow("\nEnter value to insert into BST: "));
        int value = sc.nextInt();
        TreeNode newNode = new TreeNode(value);

        if (root == null) {
            root = newNode;
            visualize("🌱 Created root node with value: " + value);
            return;
        }

        TreeNode current = root;
        TreeNode parent = null;
        visualize("Starting insertion of " + value + " from root...");

        while (true) {
            parent = current;
            if (value < current.data) {
                visualize(value + " < " + current.data + " → Moving to left subtree");
                current = current.left;
                if (current == null) {
                    parent.left = newNode;
                    visualize("Inserted " + value + " as left child of " + parent.data);
                    break;
                }
            } else {
                visualize(value + " >= " + current.data + " → Moving to right subtree");
                current = current.right;
                if (current == null) {
                    parent.right = newNode;
                    visualize("Inserted " + value + " as right child of " + parent.data);
                    break;
                }
            }
        }
    }

    public void delete() {
        if (root == null) {
            System.out.println(ColorText.red("Tree is empty!"));
            return;
        }

        System.out.print(ColorText.yellow("\nEnter value to delete from BST: "));
        int value = sc.nextInt();
        visualize("Searching for node with value " + value + " to delete...");

        TreeNode current = root;
        TreeNode parent = null;
        boolean isLeftChild = false;

        while (current != null && current.data != value) {
            parent = current;
            if (value < current.data) {
                visualize("Moving left from " + current.data + " (searching " + value + ")");
                current = current.left;
                isLeftChild = true;
            } else {
                visualize("Moving right from " + current.data + " (searching " + value + ")");
                current = current.right;
                isLeftChild = false;
            }
        }

        if (current == null) {
            visualize("❌ Value " + value + " not found in the tree!");
            return;
        }

        // Case: no child
        if (current.left == null && current.right == null) {
            visualize("Found leaf node " + value + " to delete");
            if (current == root) {
                root = null;
            } else if (isLeftChild) {
                parent.left = null;
            } else {
                parent.right = null;
            }
            visualize("Deleted leaf node " + value);
        }
        // Only left child
        else if (current.right == null) {
            visualize("Node " + value + " has only left child");
            if (current == root) {
                root = current.left;
            } else if (isLeftChild) {
                parent.left = current.left;
            } else {
                parent.right = current.left;
            }
            visualize("Replaced " + value + " with its left child");
        }
        // Only right child
        else if (current.left == null) {
            visualize("Node " + value + " has only right child");
            if (current == root) {
                root = current.right;
            } else if (isLeftChild) {
                parent.left = current.right;
            } else {
                parent.right = current.right;
            }
            visualize("Replaced " + value + " with its right child");
        }
        // Two children
        else {
            visualize("Node " + value + " has two children. Finding successor...");
            TreeNode successor = getSuccessor(current);
            visualize("Found successor: " + successor.data);

            if (current == root) {
                root = successor;
            } else if (isLeftChild) {
                parent.left = successor;
            } else {
                parent.right = successor;
            }
            successor.left = current.left;
            visualize("Replaced " + value + " with successor " + successor.data);
        }
    }

    private TreeNode getSuccessor(TreeNode node) {
        TreeNode parent = node;
        TreeNode successor = node;
        TreeNode current = node.right;

        while (current != null) {
            parent = successor;
            successor = current;
            visualize("Looking for successor: checking " + current.data);
            current = current.left;
        }

        if (successor != node.right) {
            parent.left = successor.right;
            successor.right = node.right;
        }
        return successor;
    }

    private int treeHeight(TreeNode node) {
        if (node == null) return 0;
        return Math.max(treeHeight(node.left), treeHeight(node.right)) + 1;
    }

    public void printTreeWithEdges() {
        int h = treeHeight(root);
        if (h == 0) {
            System.out.println("(empty)");
            return;
        }
        int rows = h * 2 - 1;
        int cols = (int) Math.pow(2, h) * 2;
        String[][] matrix = new String[rows][cols];
        for (int r = 0; r < rows; r++)
            for (int c = 0; c < cols; c++)
                matrix[r][c] = " ";

        fillWithEdges(root, 0, 0, cols - 1, matrix);
        for (int r = 0; r < rows; r++) {
            StringBuilder sb = new StringBuilder();
            for (int c = 0; c < cols; c++) {
                sb.append(matrix[r][c]);
            }
            System.out.println(sb);
        }
    }

    private void fillWithEdges(TreeNode node, int row, int left, int right, String[][] m) {
        if (node == null || left > right) return;
        int mid = (left + right) / 2;
        m[row][mid] = String.valueOf(node.data);
        if (node.left != null) {
            m[row + 1][mid - 1] = "/";
            fillWithEdges(node.left, row + 2, left, mid - 1, m);
        }
        if (node.right != null) {
            m[row + 1][mid + 1] = "\\";
            fillWithEdges(node.right, row + 2, mid + 1, right, m);
        }
    }
}

class GraphDS {
    private ArrayList<ArrayList<Integer>> adjList = new ArrayList<>();
    private int size;
    private final Scanner sc = new Scanner(System.in);

    public void createGraph() {
        System.out.print(ColorText.yellow("Enter number of nodes in the graph: "));
        size = sc.nextInt();
        sc.nextLine();
        System.out.print(ColorText.yellow("Enter number of edges: "));
        int edge = sc.nextInt();
        sc.nextLine();

        adjList.clear();
        for (int i = 0; i < size; i++) {
            adjList.add(new ArrayList<>());
        }

        for (int i = 0; i < edge; i++) {
            System.out.print(ColorText.yellow("Enter edge " + (i + 1) + " (format: u v): "));
            int u = sc.nextInt();
            int v = sc.nextInt();
            sc.nextLine();
            if (u < 0 || u >= size || v < 0 || v >= size) {
                System.out.println(ColorText.red("⚠ Invalid node indices, retry this edge."));
                i--;
                continue;
            }
            adjList.get(u).add(v);
            adjList.get(v).add(u);
        }
        System.out.println(ColorText.green("✔ Graph created successfully."));
    }

    public void displayAdjacencyList() {
        System.out.println(ColorText.cyan("Graph adjacency list:"));
        for (int i = 0; i < size; i++) {
            System.out.print(ColorText.blue(i + " -> "));
            Pause.pause(300);
            List<Integer> neigh = adjList.get(i);
            for (int j = 0; j < neigh.size(); j++) {
                System.out.print(ColorText.green(String.valueOf(neigh.get(j)))
                                 + (j < neigh.size() - 1 ? ColorText.blue(", ") : ""));
            }
            System.out.println();
        }
    }

    public void addEdge() {
        System.out.print(ColorText.yellow("Enter edge to add (format: u v): "));
        int u = sc.nextInt();
        int v = sc.nextInt();
        sc.nextLine();
        if (u < 0 || u >= size || v < 0 || v >= size) {
            Pause.pause(300);
            System.out.println(ColorText.red("⚠ Invalid node indices."));
            return;
        }
        adjList.get(u).add(v);
        adjList.get(v).add(u);
        Pause.pause(300);
        System.out.println(ColorText.green("✔ Edge added successfully."));
    }

    public void removeEdge() {
        System.out.print(ColorText.yellow("Enter edge to remove (format: u v): "));
        int u = sc.nextInt();
        int v = sc.nextInt();
        sc.nextLine();
        if (u < 0 || u >= size || v < 0 || v >= size) {
            Pause.pause(300);
            System.out.println(ColorText.red("⚠ Invalid node indices."));
            return;
        }
        adjList.get(u).remove(Integer.valueOf(v));
        adjList.get(v).remove(Integer.valueOf(u));
        Pause.pause(300);
        System.out.println(ColorText.green("✔ Edge removed successfully."));
    }

    private void dfsUtil(int node, boolean[] visited) {
        visited[node] = true;
        Pause.pause(300);
        System.out.print(ColorText.green(String.valueOf(node)) + " ");
        for (int neighbor : adjList.get(node)) {
            if (!visited[neighbor]) {
                dfsUtil(neighbor, visited);
            }
        }
    }

    public void bfs() {
        boolean[] visited = new boolean[size];
        Queue<Integer> queue = new LinkedList<>();
        System.out.print(ColorText.yellow("Enter starting node for BFS: "));
        int start = sc.nextInt();
        sc.nextLine();
        if (start < 0 || start >= size) {
            Pause.pause(300);
            System.out.println(ColorText.red("⚠ Invalid starting node."));
            return;
        }
        visited[start] = true;
        queue.add(start);
        System.out.println(ColorText.cyan("BFS Traversal:"));
        while (!queue.isEmpty()) {
            int node = queue.poll();
            Pause.pause(300);
            System.out.print(ColorText.green(String.valueOf(node)) + " ");
            for (int neighbor : adjList.get(node)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }
        System.out.println();
    }

    public void dfs() {
        boolean[] visited = new boolean[size];
        System.out.print(ColorText.yellow("Enter starting node for DFS: "));
        int start = sc.nextInt();
        sc.nextLine();
        if (start < 0 || start >= size) {
            System.out.println(ColorText.red("⚠ Invalid starting node."));
            return;
        }
        System.out.println(ColorText.cyan("DFS Traversal:"));
        dfsUtil(start, visited);
        System.out.println();
    }

    public void graphOperations() {
        int choice;
        do {
            System.out.println(ColorText.cyan("╔══════════════════════════════╗"));
            System.out.println(ColorText.cyan("║        GRAPH OPERATIONS      ║"));
            System.out.println(ColorText.cyan("╠══════════════════════════════╣"));
            System.out.println(ColorText.blue("║ 1 – Create a graph           ║"));
            System.out.println(ColorText.blue("║ 2 – Display the graph        ║"));
            System.out.println(ColorText.blue("║ 3 – Add an edge              ║"));
            System.out.println(ColorText.blue("║ 4 – Remove an edge           ║"));
            System.out.println(ColorText.blue("║ 5 – Perform BFS              ║"));
            System.out.println(ColorText.blue("║ 6 – Perform DFS              ║"));
            System.out.println(ColorText.red(" ║ 7 – Exit                     ║"));
            System.out.println(ColorText.cyan("╚══════════════════════════════╝"));
            System.out.print(ColorText.yellow("Enter your choice: "));
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1 -> createGraph();
                case 2 -> displayAdjacencyList();
                case 3 -> addEdge();
                case 4 -> removeEdge();
                case 5 -> bfs();
                case 6 -> dfs();
                case 7 -> System.out.println(ColorText.purple("Exiting Graph module."));
                default -> System.out.println(ColorText.red("⚠ Invalid choice. Please try again."));
            }
        } while (choice != 7);
    }
}


public class dsa {
    public static void main(String[] args) {
        System.out.println("=== Welcome to the DSA Visualizer Platform! ===");

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println(ColorText.cyan("\n--- MAIN MENU ---"));
            System.out.println(ColorText.blue("1. Visualize Sorting Methods"));
            System.out.println(ColorText.blue("2. Visualize Searching Methods"));
            System.out.println(ColorText.blue("3. Visualize Linked List"));
            System.out.println(ColorText.blue("4. Visualize Doubly Linked List"));
            System.out.println(ColorText.blue("5. Visualize Stack"));
            System.out.println(ColorText.blue("6. Visualize Queue"));
            System.out.println(ColorText.blue("7. Visualize Doubly Ended Queue"));
            System.out.println(ColorText.blue("8. Visualize Binary Search Tree"));
            System.out.println(ColorText.blue("9. Visualize Graph"));
            System.out.println(ColorText.red("10. Exit"));
            System.out.print(ColorText.yellow("Choose an option (1-10): "));
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                	System.out.print("Enter number of elements for sorting: ");
                    int n1 = scanner.nextInt();
                    int[] arr1 = new int[n1];
                    System.out.print("Enter " + n1 + " integers: ");
                    for (int i = 0; i < n1; i++) {
                        arr1[i] = scanner.nextInt();
                    }
                    Sorting sorting = new Sorting(n1, arr1);
                    sorting.sort();                    
                }
                case 2 -> {
                	System.out.print("Enter number of elements in array : ");
                    int n2 = scanner.nextInt();
                    int[] arr2 = new int[n2];
                    System.out.print("Enter " + n2 + " integers: ");
                    for (int i = 0; i < n2; i++) {
                        arr2[i] = scanner.nextInt();
                    }
                    Search search = new Search(n2, arr2);
                    search.search();
                }
                case 3 -> {
                    LinkedListDS linkedList = new LinkedListDS(); 
                    linkedList.listOperations();
                }
                case 4 -> {
                     DoublyLinkedListDS dll = new DoublyLinkedListDS(); dll.listOperations();
                }
                case 5 -> {
                     StackDS stack = new StackDS(); 
                     stack.stOperations();
                }
                case 6 -> {
                     QueueDS queue = new QueueDS();
                     queue.queueOperations();
                }
                case 7 -> {
                    DequeueProgram deque = new DequeueProgram();
                    deque.dequeOperations();
                }
                case 8 -> {
                    BSTTreeDS bst = new BSTTreeDS();
                    bst.treeOperations();
                }
                case 9 -> {
                    GraphDS graph = new GraphDS();
                    graph.graphOperations();
                }
                case 10 -> System.out.println(ColorText.purple("Thank you for using the DSA Visualizer. Goodbye!"));
                default -> System.out.println(ColorText.red("Invalid option. Please enter a number between 1-10."));
            }
        } while (choice != 10);

        scanner.close();
    }
}


