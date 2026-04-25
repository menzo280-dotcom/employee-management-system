package entities;
import java.util.Scanner;
import entities.Employee;
import java.util.ArrayList;
import java.util.List;


public class Program {
	
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        List<Employee> list = new ArrayList<>();
	        int option = 0;
	        
	        do {
	            System.out.println("\n=== Employee System ===");
	            System.out.println("1 - Register employee");
	            System.out.println("2 - List employees");
	            System.out.println("3 - Search by ID");
	            System.out.println("4 - Increase salary");
	            System.out.println("5 - Exit");
	            System.out.print("Option: ");

	            if (!sc.hasNextInt()) {
	                System.out.println(" Invalid option. Enter a number.");
	                sc.next();
	                continue;
	            }
	            option = sc.nextInt();
	            sc.nextLine();

	            switch (option) {

	                case 1:
	                    registerEmployee(list, sc);
	                    break;

	                case 2:
	                    listEmployees(list);
	                    break;

	                case 3:
	                    System.out.print("Enter employee ID: ");
	                    if (!sc.hasNextInt()) {
	                        System.out.println(" Invalid ID.");
	                        sc.next();
	                        break;
	                    }
	                    int searchId = sc.nextInt();
	                    sc.nextLine();

	                    Employee found = findById(list, searchId);
	                    if (found == null) {
	                        System.out.println("  Employee not found.");
	                    } else {
	                        System.out.println(" Employee found:");
	                        System.out.println(found);
	                    }
	                    break;

	                case 4:
	                    System.out.print("Enter employee ID: ");
	                    if (!sc.hasNextInt()) {
	                        System.out.println(" Invalid ID.");
	                        sc.next();
	                        break;
	                    }
	                    int raiseId = sc.nextInt();
	                    sc.nextLine();

	                    Employee emp = findById(list, raiseId);
	                    if (emp == null) {
	                        System.out.println(" Employee not found.");
	                        break;
	                    }

	                    System.out.print("Enter percentage: ");
	                    if (!sc.hasNextDouble()) {
	                        System.out.println(" Invalid percentage.");
	                        sc.next();
	                        break;
	                    }
	                    double pct = sc.nextDouble();
	                    sc.nextLine();

	                    emp.increaseSalary(pct);
	                    System.out.println("✅ Salary updated:");
	                    System.out.println(emp);
	                    break;

	                case 5:
	                    System.out.println(" Goodbye!");
	                    break;

	                default:
	                    System.out.println(" Invalid option.");
	            }

	        } while (option != 5);	
	        
	        sc.close();
	 }

static void listEmployees(List<Employee> list) {
    if (list.isEmpty()) {
        System.out.println(" No employees registered.");
        return;
    }
    System.out.println("\n--- Employee List ---");
    for (Employee e : list) {
        System.out.println(e);
    }
}

static Employee findById(List<Employee> list, int id) {
    for (Employee e : list) {
        if (e.getId() == id) {
            return e;
        }
    }
    return null;
}

static boolean idExists(List<Employee> list, int id) {
    return findById(list, id) != null;
}

static void registerEmployee(List<Employee> list, Scanner sc) {

    System.out.print("Enter employee ID: ");
    if (!sc.hasNextInt()) {
        System.out.println(" Invalid ID.");
        sc.next();
        return;
    }
    int id = sc.nextInt();
    sc.nextLine();

    if (idExists(list, id)) {
        System.out.println(" ID already exists.");
        return;
    }

    System.out.print("Enter name: ");
    String name = sc.nextLine();
    if (name.isBlank()) {
        System.out.println(" Name cannot be empty.");
        return;
    }

    System.out.print("Enter salary: ");
    if (!sc.hasNextDouble()) {
        System.out.println(" Invalid salary.");
        sc.next();
        return;
    }
    double salary = sc.nextDouble();
    sc.nextLine();

    list.add(new Employee(id, name, salary));
    System.out.println(" Employee registered successfully!");
}
}
