package Class;
import java.util.Scanner;

public class pracitce1 {
    public static void main(String[] args) {
            Scanner in = new Scanner(System.in);

            System.out.print("Name: ");
            String name = in.nextLine();
            System.out.print("Age: ");
            int age = in.nextInt();
            System.out.print("CGPA: ");
            float CGPA = in.nextFloat();
            System.out.print("Grade: ");
            char grade = in.next().charAt(0);

            System.out.println("Here is detailed information of Student:");
            System.out.println("Name: " + name);
            System.out.println("Age: " + age);
            System.out.println("CGPA: " + CGPA);
            System.out.println("Grade: " + grade);
        }

}
