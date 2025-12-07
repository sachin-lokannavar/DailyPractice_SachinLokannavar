import java.util.*;

public class StudentDemo {
    // Inner Student class
    static class Student {
        private String name;
        private int rollNo;
        private double marks;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getRollNo() {
            return rollNo;
        }

        public void setRollNo(int rollNo) {
            this.rollNo = rollNo;
        }

        public double getMarks() {
            return marks;
        }

        public void setMarks(double marks) {
            this.marks = marks;
        }

        Student(String name, int rollNo, double marks) {
            this.name = name;
            this.rollNo = rollNo;
            this.marks = marks;
        }

        void displayInfo() {
            System.out.println("Name: " + name);
            System.out.println("Roll No: " + rollNo);
            System.out.println("Marks: " + marks);
        }
    }

    // Main Method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student[] students = new Student[10];
        int count = 0;
        int choice;

        do {
            System.out.println("\n=== Student Management Menu ===");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student by Roll No");
            System.out.println("4. Delete Student");
            System.out.println("5. Modify Student");
            System.out.println("6. Sort by Marks (Descending)");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1: // Add Student
                    if (count < students.length) {
                        sc.nextLine(); // consume newline
                        System.out.println("Enter Name: ");
                        String name = sc.nextLine();
                        System.out.println("Enter Roll No: ");
                        int rollNo = sc.nextInt();
                        System.out.println("Enter Marks: ");
                        double marks = sc.nextDouble();
                        students[count++] = new Student(name, rollNo, marks);
                        System.out.println("Student added successfully!");
                    } else {
                        System.out.println("Student list is full!");
                    }
                    break;

                case 2: // Display Students
                    if (count == 0) {
                        System.out.println("No students to display.");
                    } else {
                        System.out.println("\n--- Student Details ---");
                        for (int i = 0; i < count; i++) {
                            students[i].displayInfo();
                            System.out.println("-------------------");
                        }
                    }
                    break;

                case 3: // Search by Roll No
                    System.out.print("Enter Roll No to search: ");
                    int searchRoll = sc.nextInt();
                    boolean found = false;
                    for (int i = 0; i < count; i++) {
                        if (students[i].getRollNo() == searchRoll) {
                            students[i].displayInfo();
                            found = true;
                            break;
                        }
                    }
                    if (!found)
                        System.out.println("Student not found!");
                    break;

                case 4: // Delete Student
                    System.out.print("Enter Roll No to delete: ");
                    int deleteRoll = sc.nextInt();
                    boolean deleted = false;
                    for (int i = 0; i < count; i++) {
                        if (students[i].getRollNo() == deleteRoll) {
                            // Shift elements left
                            for (int j = i; j < count - 1; j++) {
                                students[j] = students[j + 1];
                            }
                            students[--count] = null;
                            deleted = true;
                            System.out.println("Student deleted successfully!");
                            break;
                        }
                    }
                    if (!deleted)
                        System.out.println("Student not found!");
                    break;

                case 5: // Modify Student
                    System.out.print("Enter Roll No to modify: ");
                    int modifyRoll = sc.nextInt();
                    boolean modified = false;
                    for (int i = 0; i < count; i++) {
                        if (students[i].getRollNo() == modifyRoll) {
                            modified = true;
                            int subChoice;
                            do {
                                System.out.println("\n--- Modify Menu ---");
                                System.out.println("1. Modify Name");
                                System.out.println("2. Modify Roll No");
                                System.out.println("3. Modify Marks");
                                System.out.println("0. Exit Modify Menu");
                                System.out.print("Enter your choice: ");
                                subChoice = sc.nextInt();
                                sc.nextLine(); // consume newline

                                switch (subChoice) {
                                    case 1:
                                        System.out.print("Enter new name: ");
                                        String newName = sc.nextLine();
                                        students[i].setName(newName);
                                        System.out.println("Name updated successfully!");
                                        break;
                                    case 2:
                                        System.out.println("Enter new roll number: ");
                                        int newRoll = sc.nextInt();
                                        students[i].setRollNo(newRoll);
                                        System.out.println("Roll number updated successfully!");
                                        break;
                                    case 3:
                                        System.out.print("Enter new marks: ");
                                        double newMarks = sc.nextDouble();
                                        students[i].setMarks(newMarks);
                                        System.out.println("Marks updated successfully!");
                                        break;
                                    case 0:
                                        System.out.println("Exiting modify menu...");
                                        break;
                                    default:
                                        System.out.println("Invalid choice!");
                                }
                            } while (subChoice != 0);
                        }
                    }
                    if (!modified)
                        System.out.println("Student not found!");
                    break;

                case 6: // Sort by Marks (Descending)
                    if (count > 1) {
                        for (int i = 0; i < count - 1; i++) {
                            for (int j = 0; j < count - i - 1; j++) {
                                if (students[j].getMarks() < students[j + 1].getMarks()) {
                                    Student temp = students[j];
                                    students[j] = students[j + 1];
                                    students[j + 1] = temp;
                                }
                            }
                        }
                        System.out.println("Students sorted by marks (highest first).");
                    } else {
                        System.out.println("Not enough students to sort!");
                    }
                    break;

                case 0:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 0);

        sc.close();
    }
}