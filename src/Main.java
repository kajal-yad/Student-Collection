import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDB db = new StudentDB();

        while(true) {
            System.out.println("\n===== Student Management =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Sort by Name");
            System.out.println("6. Sort by Roll Number");
            System.out.println("7. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch(choice) {
                case 1:
                    System.out.print("Enter Roll No: ");
                    int roll = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();
                    db.addStudent(new Student(roll, name, course));
                    System.out.println("✅ Student added!");
                    break;

                case 2:
                    db.viewStudents();
                    break;

                case 3:
                    System.out.print("Enter Roll No to search: ");
                    int searchRoll = sc.nextInt();
                    Student s = db.searchStudent(searchRoll);
                    if(s != null) System.out.println("Found: " + s);
                    else System.out.println("Student not found!");
                    break;

                case 4:
                    System.out.print("Enter Roll No to delete: ");
                    int delRoll = sc.nextInt();
                    boolean deleted = db.deleteStudent(delRoll);
                    if(deleted) System.out.println("✅ Student deleted!");
                    else System.out.println("Student not found!");
                    break;

                case 5:
                    db.sortByName();
                    System.out.println("✅ Sorted by name!");
                    break;

                case 6:
                    db.sortByRollNo();
                    System.out.println("✅ Sorted by roll number!");
                    break;

                case 7:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid option! Try again.");
            }
        }
    }
}
