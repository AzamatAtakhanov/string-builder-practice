import java.util.Scanner;

public class Task10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder[] studentInfos = new StringBuilder[3];
        float averageGrade = 0;

        int i = 0;
        while (i < studentInfos.length) {
            System.out.printf("Enter student %d name: ", i + 1);
            StringBuilder name = new StringBuilder(sc.nextLine());
            if (name.isEmpty()) {
                System.out.println("Name cannot be empty");
                continue;
            }

            System.out.printf("Enter student %d age: ", i + 1);
            int age = sc.nextInt();
            sc.nextLine();
            if (age <= 0) {
                System.out.println("Age must be greater than zero");
                continue;
            }

            System.out.printf("Enter student %d grade: ", i + 1);
            int grade = sc.nextInt();
            sc.nextLine();
            if (grade < 0 || grade > 100) {
                System.out.println("Grade must be between 0 and 100");
                continue;
            }

            studentInfos[i] = new StringBuilder(name + " | Age: " + age + " | Grade: " + grade);
            averageGrade += grade;
            i++;
        }

        averageGrade = averageGrade / studentInfos.length;

        System.out.println("===== STUDENT REPORT =====");
        for (i = 0; i < studentInfos.length; i++) {
            System.out.println(i + 1 + ". " + studentInfos[i]);
        }

        System.out.println();
        System.out.printf("Average grade: %.2f", averageGrade);
    }
}
