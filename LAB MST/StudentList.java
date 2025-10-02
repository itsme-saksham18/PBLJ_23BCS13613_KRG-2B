import java.util.*;
class EmptyListException extends Exception {
    public EmptyListException(String message) {
        super(message);
    }
}

public class StudentList {
    private ArrayList<String> students;

    public StudentList() {
        students = new ArrayList<>();
    }

    public void addStudent(String name) {
        students.add(name);
        System.out.println(name + " has been added.");
    }

    public void removeStudent(String name) throws EmptyListException {
        if (students.isEmpty()) {
            throw new EmptyListException("Cannot remove from an empty list!");
        }
        if (students.remove(name)) {
            System.out.println(name + " has been removed.");
        } else {
            System.out.println(name + " not found in the list.");
        }
    }
    public void displayStudents() throws EmptyListException {
        if (students.isEmpty()) {
            throw new EmptyListException("The student list is empty!");
        }
        System.out.println("Student List: " + students);
    }
    public static void main(String[] args) {
        StudentList studentList = new StudentList();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- Student List Menu ---");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Display Students");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); 
            try {
                switch(choice) 
                {
                    case 1:
                        System.out.print("Enter student name to add: ");
                        String nameToAdd = sc.nextLine();
                        studentList.addStudent(nameToAdd);
                        break;
                    case 2:
                        System.out.print("Enter student name to remove: ");
                        String nameToRemove = sc.nextLine();
                        studentList.removeStudent(nameToRemove);
                        break;
                    case 3:
                        studentList.displayStudents();
                        break;
                    case 4:
                        System.out.println("Exiting program...");
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (EmptyListException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
