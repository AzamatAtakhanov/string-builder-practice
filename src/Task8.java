import java.util.Scanner;

public class Task8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text: ");
        StringBuffer sb = new StringBuffer(sc.nextLine());

        for (int i = 0; i < sb.length(); i++)
            if ('0' <= sb.charAt(i) && sb.charAt(i) <= '9')
                sb.replace(i, i+1, "*");

        System.out.println("Result: " + sb);
        sc.close();
    }
}
