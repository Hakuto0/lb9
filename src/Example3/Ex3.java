package Example3;

import java.util.Scanner;

public class Ex3 {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.print("Введите размер массива: ");
        int n = scanner.nextInt();

        int[] array = new int[n];

        System.out.println("Введите элементы массива:");

        inputArray(array, 0);

        System.out.println("Элементы массива:");

        outputArray(array, 0);
    }

    public static void inputArray(int[] arr, int index) {

        if (index >= arr.length) {
            return;
        }

        System.out.print("arr[" + index + "] = ");
        arr[index] = scanner.nextInt();

        inputArray(arr, index + 1);
    }

    public static void outputArray(int[] arr, int index) {

        if (index >= arr.length) {
            return;
        }

        System.out.print(arr[index] + " ");

        outputArray(arr, index + 1);
    }
}
