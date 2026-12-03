import java.util.Scanner;

class Student
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        String name;
        int rollNo;
        String division;
        int age;

        System.out.print("Enter student name: ");
        name = sc.nextLine();

        System.out.print("Enter roll number: ");
        rollNo = sc.nextInt();

        System.out.print("Enter age: ");
        age = sc.nextInt();

        System.out.print("Enter division: ");
        division = sc.next();

        System.out.println("\n----- Student Details -----");
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Age: " + age);
        System.out.println("Division: " + division);

        sc.close();
    }
}
