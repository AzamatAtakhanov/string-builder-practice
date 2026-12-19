import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter word: ");
        StringBuilder sb = new StringBuilder(sc.nextLine());
        System.out.println("Original: " + sb);
        sb.reverse();
        System.out.println("Reversed: " + sb);
        sc.close();
    }
}
