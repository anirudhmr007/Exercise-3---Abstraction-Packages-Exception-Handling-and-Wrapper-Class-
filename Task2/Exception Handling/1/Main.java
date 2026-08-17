//URK23CS1274
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("Enter the number of elements in the array");
            int n = Integer.parseInt(scanner.next());

            int[] arr = new int[n];
            System.out.println("Enter the elements in the array");
            for (int i = 0; i < n; i++) {
                arr[i] = Integer.parseInt(scanner.next());
            }

            System.out.println("Enter the index of the array element you want to access");
            int index = Integer.parseInt(scanner.next());

            System.out.println("The array element at index " + index + " = " + arr[index]);
            System.out.println("The array element successfully accessed");

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(e.getClass().getName());
            
        } catch (NumberFormatException e) {
            System.out.println(e.getClass().getName());
            
        } finally {
            scanner.close();
        }
    }
}