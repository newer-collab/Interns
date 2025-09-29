import java.util.Scanner;

public class hash {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the total elements:");
        int n;
        n = sc.nextInt();
        System.out.println("Enter the elements:");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int[] hash = new int[13];
        for (int i = 0; i < n; i++) {
            hash[arr[i]] += 1;
        }
        int q;
        q = sc.nextInt();
        while (q-- != 0) {
            System.out.println("Enter the number to be checked:");
            int number;
            number = sc.nextInt();
            System.out.println(hash[number]);
        }
    }
}
