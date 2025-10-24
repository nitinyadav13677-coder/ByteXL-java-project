import java.io.*;
import java.util.*;

class Student implements Serializable {
    String name;
    int id;
    double marks;
    Student(String name, int id, double marks) {
        this.name = name;
        this.id = id;
        this.marks = marks;
    }
}

class Employee implements Serializable {
    String name, designation;
    int id;
    double salary;
    Employee(String name, int id, String designation, double salary) {
        this.name = name;
        this.id = id;
        this.designation = designation;
        this.salary = salary;
    }
}

public class program {
    static final String EMP_FILE = "employees.dat";
    static final String STUD_FILE = "student.ser";
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1. Sum of Integers");
            System.out.println("2. Serialize & Deserialize Student");
            System.out.println("3. Add Employee");
            System.out.println("4. Display All Employees");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();
            switch (ch) {
                case 1:
                    System.out.println("Enter integers separated by spaces:");
                    String input = sc.nextLine();
                    String[] nums = input.split(" ");
                    List<Integer> list = new ArrayList<>();
                    for (String n : nums) list.add(Integer.parseInt(n));
                    int sum = 0;
                    for (Integer num : list) sum += num;
                    System.out.println("Sum: " + sum);
                    break;
                case 2:
                    try {
                        Student s = new Student("Rahul", 101, 88.5);
                        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(STUD_FILE));
                        oos.writeObject(s);
                        oos.close();
                        ObjectInputStream ois = new ObjectInputStream(new FileInputStream(STUD_FILE));
                        Student st = (Student) ois.readObject();
                        ois.close();
                        System.out.println("Name: " + st.name);
                        System.out.println("ID: " + st.id);
                        System.out.println("Marks: " + st.marks);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    break;
                case 3:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Designation: ");
                    String desig = sc.nextLine();
                    System.out.print("Enter Salary: ");
                    double sal = sc.nextDouble();
                    addEmployee(new Employee(name, id, desig, sal));
                    break;
                case 4:
                    displayEmployees();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    static void addEmployee(Employee emp) {
        try {
            List<Employee> list = new ArrayList<>();
            File f = new File(EMP_FILE);
            if (f.exists()) {
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f));
                list = (List<Employee>) ois.readObject();
                ois.close();
            }
            list.add(emp);
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(f));
            oos.writeObject(list);
            oos.close();
            System.out.println("Employee added.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void displayEmployees() {
        try {
            File f = new File(EMP_FILE);
            if (!f.exists()) {
                System.out.println("No employee records found.");
                return;
            }
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f));
            List<Employee> list = (List<Employee>) ois.readObject();
            ois.close();
            for (Employee e : list) {
                System.out.println("Name: " + e.name + ", ID: " + e.id + ", Designation: " + e.designation + ", Salary: " + e.salary);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
