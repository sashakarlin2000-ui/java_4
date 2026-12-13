package practise2;

import java.util.Scanner;

public class second {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble();
        int n = sc.nextInt();
        double power = 1;
        for (int i = 1; i <= n; i++){
            power *= a;
            System.out.println(power);
        }
    }
}