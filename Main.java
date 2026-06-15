import java.util.*;

class Employee {
int id;
String name;
String designation;
String department;
String contact;

Employee(int id, String name, String designation,
         String department, String contact) {
    this.id = id;
    this.name = name;
    this.designation = designation;
    this.department = department;
    this.contact = contact;
}

}

public class Main {

static ArrayList<Employee> employees = new ArrayList<>();

public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    String username = "admin";
    String password = "admin123";

    System.out.println("===== HRMS LOGIN =====");

    System.out.print("Username: ");
    String u = sc.nextLine();

    System.out.print("Password: ");
    String p = sc.nextLine();

    if(!u.equals(username) || !p.equals(password)) {
        System.out.println("Invalid Username or Password");
        return;
    }

    System.out.println("Login Successful");

    int choice;

    do {

        System.out.println("\n===== HRMS MENU =====");
        System.out.println("1. Add Employee");
        System.out.println("2. View Employees");
        System.out.println("3. Search Employee");
        System.out.println("4. Attendance");
        System.out.println("5. Leave Request");
        System.out.println("6. Reports");
        System.out.println("7. Exit");

        System.out.print("Enter Choice: ");
        choice = sc.nextInt();

        switch(choice) {

            case 1:

                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Designation: ");
                String des = sc.nextLine();

                System.out.print("Enter Department: ");
                String dep = sc.nextLine();

                System.out.print("Enter Contact: ");
                String con = sc.nextLine();

                employees.add(
                    new Employee(id,name,des,dep,con)
                );

                System.out.println("Employee Added Successfully");
                break;

            case 2:

                for(Employee e : employees) {

                    System.out.println("\nID: " + e.id);
                    System.out.println("Name: " + e.name);
                    System.out.println("Designation: " + e.designation);
                    System.out.println("Department: " + e.department);
                    System.out.println("Contact: " + e.contact);
                }

                break;

            case 3:

                System.out.print("Enter Employee ID: ");
                int sid = sc.nextInt();

                boolean found = false;

                for(Employee e : employees) {

                    if(e.id == sid) {

                        System.out.println("Employee Found");
                        System.out.println("Name: " + e.name);
                        System.out.println("Department: " + e.department);

                        found = true;
                    }
                }

                if(!found)
                    System.out.println("Employee Not Found");

                break;

            case 4:

                System.out.println(
                    "Attendance Recorded Successfully"
                );

                break;

            case 5:

                System.out.println(
                    "Leave Request Submitted Successfully"
                );

                break;

            case 6:

                System.out.println(
                    "Total Employees: "
                    + employees.size()
                );

                break;

            case 7:

                System.out.println("Thank You");
                break;

            default:

                System.out.println("Invalid Choice");
        }

    } while(choice != 7);
}

}
