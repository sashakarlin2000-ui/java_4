
import java.util.Scanner;

public class lists {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int q = sc.nextInt();
        LinkedList list = new LinkedList();

        for (int i = 0; i < q; i++) {
            int type = sc.nextInt();

            switch (type) {
                case 1: {
                    int x = sc.nextInt();
                    int y = sc.nextInt();
                    list.addAt(x, y);
                    break;
                }
                case 2: {
                    int x = sc.nextInt();
                    System.out.println(list.get(x - 1).element);
                    break;
                }
                case 3: {
                    int x = sc.nextInt();
                    list.removeAt(x - 1);
                    break;
                }
            }
        }

        sc.close();
    }
}

class Node {
    int element;
    Node next;

    Node(int element, Node next) {
        this.element = element;
        this.next = next;
    }
}

class LinkedList {
    Node head;
    Node tail;

    public boolean isEmpty() {
        return head == null;
    }

    public void addFirst(int element) {
        Node node = new Node(element, head);
        head = node;

        if (tail == null) {
            tail = node;
        }
    }

    public void addLast(int element) {
        Node node = new Node(element, null);

        if (isEmpty()) {
            head = tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
    }

    // Вставляет элемент после x элементов.
    public void addAt(int x, int element) {
        if (x == 0) {
            addFirst(element);
            return;
        }

        Node prev = get(x - 1);
        Node node = new Node(element, prev.next);
        prev.next = node;

        if (prev == tail) {
            tail = node;
        }
    }

    // Индексация начинается с 0.
    public Node get(int index) {
        Node current = head;

        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        return current;
    }

    // Удаляет элемент по индексу, начиная с 0.
    public void removeAt(int index) {
        if (index == 0) {
            head = head.next;

            if (head == null) {
                tail = null;
            }
            return;
        }

        Node prev = get(index - 1);
        Node current = prev.next;

        prev.next = current.next;

        if (current == tail) {
            tail = prev;
        }
    }
}
