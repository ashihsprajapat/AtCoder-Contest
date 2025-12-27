import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();
        int arrB[] = new int[m];
        for (int i = 0; i < m; i++)
            arrB[i] = sc.nextInt();
        int sum = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                sum += Math.abs(arr[i] - arrB[j]);
            }
        }
        System.out.println(sum % 998244353);
    }

}
