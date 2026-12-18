package StudentManagement;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
public class StudManagement {
    static class Student{
        private final int id;
        private String name;
        private int age;
        private String course;

        Student(int id, String name, int age, String course){
            this.id = id;
            this.name = name;
            this.age = age;
            this.course = course;
        }

        int getId() { return id; }
        String getName() { return name; }
        int getAge() {return age; }
        String getCourse() {return course; }

        void setName(String name) {this.name = name; }
        void setAge(int age) {this.age = age; }
        void setCourse(String course) {this.course = course; }

        String toCsv(){
            return id + "," + name + "," + age + "," + course;
        }

        @Override
        public String toString(){
            return String.format("%-5d %-20s %-5d %-20s", id, name, age, course);
        }

    }

    private static final String FILE_NAME = "students.csv";
    private static final ArrayList<Student> students = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);
    private static int nextId = 1;

    public static void main(String[] args) {
        loadFromFile();

        boolean running = true;
        while(running){
            printMenu();
            int choice = readInt("Choose an option: ");
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    saveToFile();
                    System.out.println("Data saved!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option, try again!");
                    break;
            }
        }
    }

    private static void printMenu(){
        System.out.println("===== STUDENT MANAGEMENT SYSTEM =====");
        System.out.println("1. Add student");
        System.out.println("2. View all students");
        System.out.println("3. Search student");
        System.out.println("4. Update student");
        System.out.println("5. Delete student");
        System.out.println("6. Save and exit");
    }
    private static void addStudent(){
        String name = readText("Name: ");
        int age = readInt("Age: ");
        String course = readText("Course: ");

        Student s = new Student(nextId++, name, age, course);
        students.add(s);
        saveToFile();
        System.out.println("Student added with ID" + s.getId());
    }

    private static void viewStudents(){
        if (students.isEmpty()) {
            System.out.println("No students yet!");
            return;
        }
        printHeader();
        for (Student s : students){
            System.out.println(s);
        }
    }

    private static void searchStudent(){
        String keyword = readText("Enter name or course to search:").toLowerCase();
        boolean found = false;

        for (Student s : students){
            if (s.getName().toLowerCase().contains(keyword) || s.getCourse().toLowerCase().contains(keyword)) {
                if (!found) printHeader();
                System.out.println(s);
                found = true;
            }
        }
        if (!found) System.out.println("No matching students!");
    }

    private static void updateStudent(){
        int id = readInt("Enter student ID to update: ");
        Student s = findById(id);
        if (s == null) {
            System.out.println("Student not found!");
            return;
        }
        System.out.println("Leave blank to keep the current value!");
        String name = readOptional("Name [" + s.getName() +"]:");
        if (!name.isEmpty()) s.setName(name);

        String ageText = readOptional("Age [" + s.getAge() +"]");
        if (!ageText.isEmpty()) {
            try {
                s.setAge(Integer.parseInt(ageText));
            } catch (NumberFormatException e) {
                System.out.println("Invalid age, keeping old value!");
            }
        }
        String course = readOptional("Course [" + s.getCourse() +"]:");
        if (!course.isEmpty()) s.setCourse(course);

        saveToFile();
        System.out.println("Student updated!");
    }

    private static void deleteStudent(){
        int id = readInt("Enter student ID to delete:");
        Student s = findById(id);
        if (s == null) {
            System.out.println("Student not found!");
            return;
        }
        students.remove(s);
        saveToFile();
        System.out.println("Student deleted!");
    }

    private static Student findById(int id){
        for (Student s : students){
            if (s.getId() == id) return s;
        }
        return null;
    }

    private static void saveToFile(){
        try (PrintWriter out = new PrintWriter(new FileWriter(FILE_NAME))){
            for (Student s: students){
                out.println(s.toCsv());
            }
        } catch (IOException e){
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    private static void loadFromFile(){
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null){
                String[] parts = line.split(",");
                if (parts.length != 4) continue;
                int id = Integer.parseInt(parts[0]);
                students.add(new Student(id, parts[1], Integer.parseInt(parts[2]), parts[3]));
                if (id >= nextId) nextId = id + 1;

            }
        } catch (IOException | NumberFormatException e){
            System.out.println("Error loading file:" + e.getMessage());
        }
    }
    
    // INPUT HELPERS
    private static void printHeader(){
        System.out.println(String.format("%-5s %-20s %-5s %-20s", "ID", "Name", "Age", "Course"));
        System.out.println("-".repeat(53));
    }

    private static String readText(String prompt){
        while (true){
            System.out.println(prompt);
            String input = scanner.nextLine().trim().replace(",", " ");
            if (!input.isEmpty()) return input;
            System.out.println("This field cannot be empty!");
        }
    }

    private static String readOptional(String prompt){
        System.out.println(prompt);
        return scanner.nextLine().trim().replace(",", " ");
    }

    private static int readInt(String prompt){
        while (true){
            System.out.println(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e){
                System.out.println("Enter a valid number!");
            }
        }
    }


}
