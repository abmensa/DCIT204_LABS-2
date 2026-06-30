import java.util.Scanner;



public class PairSum {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);



        System.out.print("Enter the number of elements in the array: ");

        int n = s.nextInt();



        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {

            System.out.print("Enter element " + i + ": ");

            arr[i] = s.nextInt();

        }



        System.out.print("Enter the target sum: ");

        int target = s.nextInt();



        boolean found = false;



        for (int i = 0; i < n && !found; i++) {

            for (int j = i + 1; j < n; j++) {

                if (arr[i] + arr[j] == target) {

                    System.out.println("The  Pair has been found ");

                    System.out.println("Index " + i + " (value " + arr[i] +

                            ") + Index " + j + " (value " + arr[j] + ") = " + target);

                    System.out.println(arr[i] + " + " + arr[j] + " = " + target);

                    found = true;

                    break;

                }

            }

        }



        if (!found) {

            System.out.println("\nNo pair found that sums to " + target + ".");

        }



        s.close();

    }

}