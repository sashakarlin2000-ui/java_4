package algorithms;

import java.io.*;

public class n1 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine().trim());
        int[] arr = new int[n];

        String[] input = br.readLine().trim().split("\\s+");

        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(input[i]);
        }

        quickSort(arr, 0, n - 1);

        PrintWriter out = new PrintWriter(System.out);

        for (int i = 0; i < n; i++) {
            out.print(arr[i] + " ");
        }

        out.println();
        out.flush();
    }

    public static void quickSort(int[] arr, int l, int r) {
        if (l >= r) {
            return;
        }

        int mid = l + (r - l) / 2;
        int pivot = arr[mid];

        int temp = arr[mid];
        arr[mid] = arr[r];
        arr[r] = temp;

        int i = l - 1;

        for (int j = l; j < r; j++) {
            if (arr[j] < pivot) {
                i++;

                temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        temp = arr[i + 1];
        arr[i + 1] = arr[r];
        arr[r] = temp;

        int p = i + 1;

        quickSort(arr, l, p - 1);
        quickSort(arr, p + 1, r);
    }
}