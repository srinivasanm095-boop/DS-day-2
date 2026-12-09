import java.util.Arrays;
import java.util.Scanner;

public class Hero26{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {1, 2, 3, 4, 5};

        System.out.print("Enter K: ");
        int k = sc.nextInt();

        k = k % arr.length;

        for (int j = 0; j < k; j++) {
            int last = arr[arr.length - 1];

            for (int i = arr.length - 1; i > 0; i--) {
                arr[i] = arr[i - 1];
            }

            arr[0] = last;
        }

        System.out.println(Arrays.toString(arr));
    }
}
