import java.util.Scanner;

public class Question5_StudentMarks {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[][] marks = new int[3][3];

        for(int student = 0; student < 3; student++){

            System.out.println("Enter marks for Student " + (student + 1));

            for(int subject = 0; subject < 3; subject++){

                System.out.print("Subject " + (subject + 1) + ": ");
                marks[student][subject] = input.nextInt();

            }

        }

        System.out.println("\nStudent Marks Table");

        for(int student = 0; student < 3; student++){

            System.out.print("Student " + (student + 1) + ": ");

            for(int subject = 0; subject < 3; subject++){

                System.out.print(marks[student][subject] + " ");

            }

            System.out.println();
        }

    }
}
