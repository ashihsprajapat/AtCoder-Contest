import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[][] = new int[3][n];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = j == 0 ? arr[i][j] : arr[i][j - 1] + arr[i][j];
            }
        }
        for (int j = n - 1; j >= 0; j--) {
            arr[2][j] = j == n - 1 ? arr[2][j] : arr[2][j + 1] + arr[2][j];
        }
        int max = 0;
        for (int i = 1; i <= n - 2; i++) {
            for (int j = i; j <= n - 2; j++) {
                int sum = arr[0][i - 1];
                int val = arr[1][j] - arr[1][i - 1];
                sum += val;
                sum += arr[2][j + 1];
                max = Math.max(max, sum);
            }

        }

        System.out.println(max);

    }
}