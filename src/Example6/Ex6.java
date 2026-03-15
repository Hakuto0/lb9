package Example6;

import java.util.HashMap;
import java.util.Map;

public class Ex6 {

    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<>();

        map.put(0, "apple");
        map.put(1, "banana");
        map.put(2, "orange");
        map.put(3, "melon");
        map.put(4, "cherry");
        map.put(5, "grapes");
        map.put(6, "pineapple");
        map.put(7, "kiwi");
        map.put(8, "strawberry");
        map.put(9, "mango");

        System.out.println("Ключ > 5:");
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            if (entry.getKey() > 5) {
                System.out.println(entry.getValue());
            }
        }

        System.out.print("\nСтроки с ключом = 0: ");
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            if (entry.getKey() == 0) {
                System.out.print(entry.getValue() + ", ");
            }
        }

        int product = 1;

        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            if (entry.getValue().length() > 5) {
                product *= entry.getKey();
            }
        }

        System.out.println("\n\nПроизведение ключей (длина строки > 5): " + product);
    }
}

