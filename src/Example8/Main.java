package Example8;

public class Main {

    public static void main(String[] args) {

        LinkedListExample list = new LinkedListExample();

        list.createHead(5);

        System.out.println(list.toString());

        list.AddFirst(100);
        list.AddLast(200);

        System.out.println(list.toString());

        list.RemoveFirst();
        list.RemoveLast();

        System.out.println(list.toString());
    }
}

