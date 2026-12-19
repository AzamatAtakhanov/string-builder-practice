import java.util.Scanner;

public class Task7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter sentence: ");
        StringBuffer sb = new StringBuffer(sc.nextLine());

        for (int i = 0; i < sb.length(); i++)
            if (sb.charAt(i) == ' ')
                sb.deleteCharAt(i);

        System.out.println("Result: " + sb);
    }
}
