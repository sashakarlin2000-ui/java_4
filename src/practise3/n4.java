package practise3;

import java.util.Scanner;

public class n4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[][] a = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        int top = 0;

        int bot = n - 1;
        int l = 0;
        int r = n - 1;

        while (top <= bot && l <= r) {

            for (int i = top; i <= bot; i++) {
                System.out.print(a[i][l] + " ");
            }
            l++;

            for (int j = l; j <= r; j++) {
                System.out.print(a[bot][j] + " ");
            }
            bot--;

            if (l <= r) {
                for (int i = bot; i >= top; i--) {
                    System.out.print(a[i][r] + " ");
                }
                r--;
            }

            if (top <= bot) {
                for (int j = r; j >= l; j--) {
                    System.out.print(a[top][j] + " ");
                }
                top++;
            }
        }
    }
}