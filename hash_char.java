import java.util.Scanner;

public class hash_char {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the characters:");
        String s;
        s= sc.next();

        int[] hash = new int[26];
        for (int i = 0; i < s.length(); i++) {
            hash[s.charAt(i) - 'a']++;
        }
        int q;
        q = sc.nextInt();
        while (q-- > 0) {
            System.out.println("Enter the character to be checked:");
            char c;
            c = sc.next().charAt(0);
            System.out.println(hash[c - 'a']);
    }
}
}
