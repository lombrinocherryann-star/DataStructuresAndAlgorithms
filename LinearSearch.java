import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int size = input.nextInt();

        int[] numbers = new int[size];

        for (int i = 0; i < size; i++) {
            System.out.print("Enter value at index " + i + ": ");
            numbers[i] = input.nextInt();
        }

        System.out.print("\nEnter value to search: ");
        int searchValue = input.nextInt();

        int foundIndex = -1;

        for (int i = 0; i < size; i++) {
            if (numbers[i] == searchValue) {
                foundIndex = i;
                break;
            }
        }

        if (foundIndex != -1) {
            System.out.println("\n" + searchValue +
                    " found at index " + foundIndex + ".");
        } else {
            System.out.println("\n" + searchValue +
                    " not found in the array.");
        }

        System.out.println("\nTime Complexity: O(n)");

        input.close();
    }
}