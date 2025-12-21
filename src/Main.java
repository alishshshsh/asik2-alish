import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new java.util.Scanner(System.in);
        Human human = new Human("Olzhas", 20, true);
        Employee employee = new Employee("Almas", 30, true, "Factory", 70000.5f);
        System.out.println("Name:");
        String name = scanner.nextLine();
        System.out.println("University:");
        String uni = scanner.nextLine();
        System.out.println("Age:");
        int age = scanner.nextInt();
        System.out.println("Gpa");
        float gpa = scanner.nextFloat();
        Student s = new Student(name, age, true, uni, gpa);
        System.out.println("Result");
        s.setGpa(gpa + 1.0f);
        System.out.println("New ball " + s.getName() + ": " + s.getGpa());
        human.info();
        human.walk();
        employee.walk();
        s.walk();
        System.out.println("Static" + Employee.status);
        scanner.close();
    }
}