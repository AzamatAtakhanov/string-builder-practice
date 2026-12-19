import java.util.Scanner;

public class Task9 {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello");

        boolean isRunning = true;
        while (isRunning) {
            renderMenu();
            System.out.print("Choose (1-6): ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    userAppendText(sb);
                    break;
                case 2:
                    userInsertText(sb);
                    break;
                case 3:
                    userDeleteChar(sb);
                    break;
                case 4:
                    sb.reverse();
                    break;
                case 5:
                    System.out.println("Your text is " + sb);
                    break;
                case 6:
                    isRunning = false;
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }

    }

    public static void renderMenu(){
        System.out.println("===== TEXT EDITOR =====");
        System.out.println("1. Append text");
        System.out.println("2. Insert text");
        System.out.println("3. Delete character");
        System.out.println("4. Reverse text");
        System.out.println("5. Show text");
        System.out.println("6. Exit");
    }

    public static void userAppendText(StringBuilder sb){
        System.out.print("Enter text to append: ");
        StringBuilder text = new StringBuilder(sc.nextLine());
        sb.append(text);
        System.out.println("Appended successfully");
    }

    public static void userInsertText(StringBuilder sb){
        System.out.print("Enter text to insert: ");
        StringBuilder text = new StringBuilder(sc.nextLine());
        if (text.isEmpty()){
            System.out.println("Text cannot be empty");
            userInsertText(sb);
        }
        System.out.print("Which index at: ");
        int index = sc.nextInt();
        if (index < 0 || index > text.length()){
            System.out.println("Index can be between 0 and " + (text.length()-1));
            userInsertText(sb);
        }
        sb.insert(index, text);
        System.out.println("Inserted successfully");
    }

    public static void userDeleteChar(StringBuilder sb){
        System.out.printf("Enter character to delete(0 - %d): ", sb.length() - 1);
        int index = sc.nextInt();
        sb.deleteCharAt(index);
        System.out.println("Deleted successfully");
    }

    public static void userReverse(StringBuilder sb){
        sb = sb.reverse();
        System.out.println("Reversed successfully");
    }
}
