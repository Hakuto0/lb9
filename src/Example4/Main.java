package Example4;

public class Main {

    public static void main(String[] args) {

        Node head = null;

        for (int i = 5; i >= 1; i--) {
            head = new Node(i, head); // breakpoint
        }

        Node ref = head;

        while (ref != null) {
            System.out.print(ref.value + " ");
            ref = ref.next;
        }
    }
}


