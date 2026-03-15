package Example8;

public class LinkedListExample {

    Node head;
    public void createHead(int n) {
        for (int i = 1; i <= n; i++) {
            head = new Node(i, head);
        }
    }
    public void createTail(int n) {

        head = new Node(1, null);
        Node tail = head;

        for (int i = 2; i <= n; i++) {
            Node newNode = new Node(i, null);
            tail.next = newNode;
            tail = newNode;
        }
    }
    public String toString() {

        String result = "";
        Node ref = head;

        while (ref != null) {
            result += ref.value + " ";
            ref = ref.next;
        }

        return result;
    }
    public void AddFirst(int value) {
        head = new Node(value, head);
    }
    public void AddLast(int value) {

        Node newNode = new Node(value, null);

        if (head == null) {
            head = newNode;
            return;
        }

        Node ref = head;

        while (ref.next != null) {
            ref = ref.next;
        }

        ref.next = newNode;
    }
    public void Insert(int position, int value) {

        Node newNode = new Node(value, null);

        Node ref = head;
        int k = 1;

        while (ref.next != null && k < position - 1) {
            ref = ref.next;
            k++;
        }

        newNode.next = ref.next;
        ref.next = newNode;
    }
    public void RemoveFirst() {
        if (head != null) {
            head = head.next;
        }
    }
    public void RemoveLast() {

        if (head == null || head.next == null) {
            head = null;
            return;
        }

        Node ref = head;

        while (ref.next.next != null) {
            ref = ref.next;
        }

        ref.next = null;
    }
    public void Remove(int position) {

        Node ref = head;
        int k = 1;

        while (ref.next != null && k < position - 1) {
            ref = ref.next;
            k++;
        }

        ref.next = ref.next.next;
    }
    public void createHeadRec(int n) {
        if (n == 0) return;

        head = new Node(n, head);
        createHeadRec(n - 1);
    }
    public Node createTailRec(Node node, int n) {

        if (n == 0)
            return node;

        Node newNode = new Node(n, null);

        if (node == null) {
            head = newNode;
            node = newNode;
        } else {
            node.next = newNode;
            node = newNode;
        }

        return createTailRec(node, n - 1);
    }
    public String toStringRec(Node node) {

        if (node == null)
            return "";

        return node.value + " " + toStringRec(node.next);
    }
}

