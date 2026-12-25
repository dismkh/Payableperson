import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Person> people = new ArrayList<>();

        System.out.print("The amount of employees: ");
        int employeeCount = Integer.parseInt(sc.nextLine().trim());

        for (int i = 0; i < employeeCount; i++){
            System.out.print("Employee " + (i + 1));
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Surname: ");
            String surname = sc.nextLine();
            System.out.print("Position: ");
            String position = sc.nextLine();
            System.out.print("Salary: ");
            double salary = Double.parseDouble(sc.nextLine().trim().replace(',', '.'));

            people.add(new Employee(name, surname, position, salary));
        }

        System.out.print("The amount of students: ");
        int studentCount = Integer.parseInt(sc.nextLine().trim());

        for (int i = 0; i < studentCount; i++){
            System.out.print("Student: " + (i + 1));
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Surname: ");
            String surname = sc.nextLine();
            System.out.print("GPA: ");
            double gpa = Double.parseDouble(sc.nextLine().trim().replace(',', '.'));

            people.add(new Student(name, surname, gpa));
        }

        sc.close();

        Collections.sort(people);

        System.out.println();
        printData(people);
    }

    public static void printData(Iterable<Person> people) {
        for(Person person : people) {
            System.out.printf(Locale.US, "%s earns %.2f tenge%n", person, person.getPaymentAmount());
        }
    }
}
