import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        if (n < 1){
            System.out.println("Invalid number");
            return;
        }

        StringBuilder sb = new StringBuilder();

        String sep = "";
        for (int i = 1; i <= n; i++) {
            sb.append(sep + i);
            sep = ", ";
        }

        System.out.println("Result: " + sb);

        sc.close();
    }
}
