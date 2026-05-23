import java.util.Arrays;
import java.util.Scanner;

public class DeleteArrayElement {
    public static void main(String[] args) {

        int[] arr = {10, 4, 6, 7, 8, 6, 0, 0, 0};
        System.out.println("Former array: " + Arrays.toString(arr));

        Scanner scanner = new Scanner(System.in);

        int number;
        boolean check = false;

        do {
            System.out.print("Enter array's element you want to delete: ");
            number = scanner.nextInt();

            for (int j : arr) {
                if (j == number) {
                    check = true;
                    break;
                }
            }
            if (!check) {
                System.out.println("There's no \"" + number + "\" in the array");
            }

        } while (!check);

        System.out.println("Index(es) of " + number + " in the array: ");
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == number) {
                System.out.println("Index: " + i);
                count++;
            }
        }

        int index = -1;

        if (count > 1) {
            boolean valid = false;
            do {
                System.out.println("Which index do you want to delete?");
                index = scanner.nextInt();
                if (index >= 0 && index < arr.length && arr[index] == number) {
                    valid = true;
                } else {
                    System.out.println("Please choose a valid index!");
                }
            } while (!valid);
        } else {
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] == number) {
                    index = i;
                    break;
                }
            }
        }

        for (int i = index; i < arr.length - 1; i++) {
            arr[i] = arr[i + 1];
        }
        arr[arr.length - 1] = 0;

        System.out.println("After deletion: " + Arrays.toString(arr));

        scanner.close();
    }
}
