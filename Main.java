import java.util.Scanner;
import java.util.Random;
import java.time.LocalTime;
import java.time.Duration;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("Розмір масиву: ");
        int n = Integer.parseInt(sc.nextLine());
        System.out.print("Діапазон значень (мін макс): ");
        int min = sc.nextInt();
        int max = sc.nextInt();
        System.out.print("Сортування: 1 - за зростанням, 2 - за спаданням: ");
        int order = sc.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = rand.nextInt(max - min + 1) + min;

        System.out.println("Масив до сортування:");
        printArray(arr);

        LocalTime start = LocalTime.now();
        bubbleSort(arr, order == 1);
        LocalTime end = LocalTime.now();

        System.out.println("\nМасив після сортування:");
        printArray(arr);

        long millis = Duration.between(start, end).toMillis();
        long nanos = Duration.between(start, end).toNanos();

        System.out.println("\nБуло відсортовано " + n + " елементів за " + millis + " мс (" + nanos + " нс).");
    }

    public static void bubbleSort(int[] arr, boolean ascending) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                boolean condition = ascending ? (arr[j] > arr[j + 1]) : (arr[j] < arr[j + 1]);
                if (condition) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void printArray(int[] arr) {
        for (int val : arr) System.out.print(val + " ");
        System.out.println();
    }
}