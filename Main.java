import java.util.*;
import java.io.*;
import java.text.SimpleDateFormat;

class Employee implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String name;
    private String department;
    private String position;
    private double salary;
    private Date joinDate;

    public Employee(String id, String name,
                    String department,
                    String position,
                    double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.position = position;
        this.salary = salary;
        this.joinDate = new Date();
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public String getPosition() {
        return position;
    }

    public double getSalary() {
        return salary;
    }

    public Date getJoinDate() {
        return joinDate;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        SimpleDateFormat sdf =
                new SimpleDateFormat("dd-MM-yyyy");

        return "\nEmployee ID : " + id +
               "\nName        : " + name +
               "\nDepartment  : " + department +
               "\nPosition    : " + position +
               "\nSalary      : ₹" + salary +
               "\nJoin Date   : " +
               sdf.format(joinDate);
    }
}

class EmployeeManagementSystem {
    private ArrayList<Employee> employees;
    private HashMap<String, Employee> employeeMap;
    private Scanner scanner;

    private static final String DATA_FILE =
            "employee.dat";

    public EmployeeManagementSystem() {
        employees = new ArrayList<>();
        employeeMap = new HashMap<>();
        scanner = new Scanner(System.in);
        loadEmployeesFromFile();
    }

    // Add Employee
    public void addEmployee() {
        System.out.print("Enter Employee ID: ");
        String id = scanner.nextLine().trim();

        if (employeeMap.containsKey(id)) {
            System.out.println(
                    "Employee ID already exists!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Department: ");
        String department =
                scanner.nextLine();

        System.out.print("Enter Position: ");
        String position =
                scanner.nextLine();

        double salary;

        while (true) {
            try {
                System.out.print(
                        "Enter Salary: ");
                salary = Double.parseDouble(
                        scanner.nextLine());

                if (salary >= 0)
                    break;

                System.out.println(
                        "Salary cannot be negative!");
            } catch (NumberFormatException e) {
                System.out.println(
                        "Invalid salary!");
            }
        }

        Employee emp = new Employee(
                id, name, department,
                position, salary);

        employees.add(emp);
        employeeMap.put(id, emp);

        System.out.println(
                "Employee added successfully!");
    }

    // View Employees
    public void displayAllEmployees() {
        if (employees.isEmpty()) {
            System.out.println(
                    "No employees found!");
            return;
        }

        for (Employee emp : employees) {
            System.out.println(emp);
            System.out.println(
                    "----------------------");
        }
    }

    // Search Employee
    public void searchEmployee() {
        System.out.print(
                "Enter Employee ID: ");
        String id = scanner.nextLine();

        Employee emp =
                employeeMap.get(id);

        if (emp == null) {
            System.out.println(
                    "Employee not found!");
        } else {
            System.out.println(emp);
        }
    }

    // Update Employee
    public void updateEmployee() {
        System.out.print(
                "Enter Employee ID: ");
        String id = scanner.nextLine();

        Employee emp =
                employeeMap.get(id);

        if (emp == null) {
            System.out.println(
                    "Employee not found!");
            return;
        }

        System.out.print(
                "Enter New Name: ");
        emp.setName(
                scanner.nextLine());

        System.out.print(
                "Enter New Department: ");
        emp.setDepartment(
                scanner.nextLine());

        System.out.print(
                "Enter New Position: ");
        emp.setPosition(
                scanner.nextLine());

        System.out.print(
                "Enter New Salary: ");
        emp.setSalary(
                Double.parseDouble(
                        scanner.nextLine()));

        System.out.println(
                "Employee updated successfully!");
    }

    // Delete Employee
    public void deleteEmployee() {
        System.out.print(
                "Enter Employee ID: ");
        String id = scanner.nextLine();

        Employee emp =
                employeeMap.get(id);

        if (emp == null) {
            System.out.println(
                    "Employee not found!");
            return;
        }

        employees.remove(emp);
        employeeMap.remove(id);

        System.out.println(
                "Employee deleted successfully!");
    }

    // Reports
    public void generateReports() {
        System.out.println(
                "\n===== REPORT =====");

        System.out.println(
                "Total Employees : "
                        + employees.size());

        double totalSalary = 0;

        for (Employee emp : employees) {
            totalSalary +=
                    emp.getSalary();
        }

        System.out.println(
                "Total Salary : ₹"
                        + totalSalary);

        if (!employees.isEmpty()) {
            System.out.println(
                    "Average Salary : ₹"
                            + (totalSalary /
                            employees.size()));
        }
    }

    // Save File
    public void saveEmployeesToFile() {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(
                             new FileOutputStream(
                                     DATA_FILE))) {

            oos.writeObject(
                    employees);

            System.out.println(
                    "Data saved successfully!");

        } catch (IOException e) {
            System.out.println(
                    "Error saving file.");
        }
    }

    // Load File
    @SuppressWarnings("unchecked")
    public void loadEmployeesFromFile() {
        File file =
                new File(DATA_FILE);

        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream ois =
                     new ObjectInputStream(
                             new FileInputStream(
                                     DATA_FILE))) {

            employees =
                    (ArrayList<Employee>)
                            ois.readObject();

            employeeMap.clear();

            for (Employee emp :
                    employees) {
                employeeMap.put(
                        emp.getId(), emp);
            }

        } catch (Exception e) {
            System.out.println(
                    "Error loading file.");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        EmployeeManagementSystem ems =
                new EmployeeManagementSystem();

        Scanner sc =
                new Scanner(System.in);

        while (true) {
            System.out.println(
                    "\n===== Employee Management System =====");
            System.out.println(
                    "1. Add New Employee");
            System.out.println(
                    "2. View All Employees");
            System.out.println(
                    "3. Search Employee");
            System.out.println(
                    "4. Update Employee");
            System.out.println(
                    "5. Delete Employee");
            System.out.println(
                    "6. Generate Reports");
            System.out.println(
                    "7. Save to File");
            System.out.println(
                    "8. Load from File");
            System.out.println(
                    "9. Exit");

            System.out.print(
                    "Enter Choice: ");

            int choice =
                    Integer.parseInt(
                            sc.nextLine());

            switch (choice) {
                case 1:
                    ems.addEmployee();
                    break;

                case 2:
                    ems.displayAllEmployees();
                    break;

                case 3:
                    ems.searchEmployee();
                    break;

                case 4:
                    ems.updateEmployee();
                    break;

                case 5:
                    ems.deleteEmployee();
                    break;

                case 6:
                    ems.generateReports();
                    break;

                case 7:
                    ems.saveEmployeesToFile();
                    break;

                case 8:
                    ems.loadEmployeesFromFile();
                    System.out.println(
                            "Data loaded successfully!");
                    break;

                case 9:
                    System.out.println(
                            "Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println(
                            "Invalid choice!");
            }
        }
    }
}

