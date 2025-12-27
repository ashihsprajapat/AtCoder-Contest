
import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();

        int ans[] = new int[n];
        ans[0] = -1;

        for (int i = 1; i < n; i++) {
            int j = i - 1;
            while (j >= 0 && arr[i] > arr[j]) {
                j--;
            }
            if (j < 0)
                ans[i] = -1;
            else
                ans[i] = j;
        }

        System.out.println(n);
        for (int val : ans)
            System.out.println(val);

    }
}
