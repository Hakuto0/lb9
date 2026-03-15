package Example5;

public class Ex5Tail {
    public static void main(String[] args) {

        Node head = new Node(1, null);
        Node tail = head;

        for (int i = 2; i <= 5; i++) {
            Node newNode = new Node(i, null);
            tail.next = newNode;
            tail = newNode;
        }

        Node ref = head;

        while (ref != null) {
            System.out.print(ref.value + " ");
            ref = ref.next;
        }
    }
}
