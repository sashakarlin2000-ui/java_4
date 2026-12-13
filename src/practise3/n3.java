package practise3;

import java.util.Arrays;
import java.util.Scanner;

public class n3 {
    static int[] prefixSum(int[] arr) {
        int[] b = new int[arr.length];
        b[0] = arr[0];
        for (int i = 1; i < arr.length; i++) {
            b[i] = arr[i] + b[i - 1];
        }
        return b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("введите размер массива");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("введите элементы массива");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int[] b = prefixSum(a);
        System.out.println(Arrays.toString(b));

    }

}

