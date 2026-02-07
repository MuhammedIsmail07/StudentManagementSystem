import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        StudentService service = new StudentService();
        Scanner sc = new Scanner(System.in);


System.out.println("==== LOGIN ====");
System.out.print("Username: ");
String username = sc.nextLine();

System.out.print("Password: ");
String password = sc.nextLine();

User loggedInUser = AuthService.login(username, password);

if (loggedInUser == null) {
    System.out.println("Invalid login!");
    return;
}
if (loggedInUser.getRole().equals("ADMIN")) {

    while (true) {
        System.out.println("\n--- ADMIN MENU ---");
        System.out.println("1. Add Student");
        System.out.println("2. View Students");
        System.out.println("3. Search Student");
        System.out.println("4. Delete Student");
        System.out.println("5. Logout");

        int choice = sc.nextInt();

       
 switch (choice) {

                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Course: ");
                    String course = sc.nextLine();

                    service.addStudent(new Student(id, name, age, course));
                    System.out.println("Student added!");
                    break;
case 2:
                    service.viewStudents();
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    int searchId = sc.nextInt();
                    Student s = service.searchStudent(searchId);
                    System.out.println(s != null ? s : "Student not found");
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    int deleteId = sc.nextInt();
                    System.out.println(
                        service.deleteStudent(deleteId)
                        ? "Deleted successfully"
                        : "Student not found"
                    );
                    break;

                case 5:
                    System.out.println("Exiting...");
                    return;
    }
}}
else {

    while (true) {
        System.out.println("\n--- USER MENU ---");
        System.out.println("1. View Students");
        System.out.println("2. Search Student");
        System.out.println("3. Logout");

        int choice = sc.nextInt();

        switch (choice) {
            case 1: service.viewStudents(); break;
            case 2:System.out.print("Enter ID: ");
                    int searchId = sc.nextInt();
                    Student s = service.searchStudent(searchId);
                    System.out.println(s != null ? s : "Student not found");
                    break;


            case 3:  System.out.println("Exiting...");
return;
        }
    }
}


         
                      
        }
    
}
