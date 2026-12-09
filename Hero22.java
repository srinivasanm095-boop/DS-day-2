import java.util.Scanner;

public class Hero22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int m = sc.nextInt();
        int[] b = new int[m];

        for (int i = 0; i < m; i++) {
            b[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            boolean found = false;

            for (int j = 0; j < m; j++) {
                if (a[i] == b[j]) {
                    found = true;
                    break;
                }
            }

            if (found) {
                boolean duplicate = false;

                for (int k = 0; k < i; k++) {
                    if (a[i] == a[k]) {
                        duplicate = true;
                        break;
                    }
                }

                if (!duplicate) {
                    System.out.print(a[i] + " ");
                }
            }
        }
    }
}