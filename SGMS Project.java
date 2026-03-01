import java.util.Scanner;
import java.util.ArrayList;

class Student {
    private String name;
    private int id;
    private ArrayList<Double> grades;

    public Student(String name,int id){
        this.name = name;
        this.id = id;
        this.grades = new ArrayList<>();
    }
    public void addGrade(double grade) {
        grades.add(grade);
    }
    public double averageCalculate() {
        if (grades.isEmpty()){
            return 0;
        }
        double sum = 0;
        for (double grade : grades) {
            sum += grade;
        }
        return sum / grades.size();
    }

    public String getLetterGrade(double avg) {
        if (avg >= 96 && avg <= 100) return "A+";
        else if (avg >= 92) return "A";
        else if (avg >= 88) return "A-";
        else if (avg >= 84) return "B+";
        else if (avg >= 80) return "B";
        else if (avg >= 76) return "B-";
        else if (avg >= 72) return "C+";
        else if (avg >= 68) return "C";
        else if (avg >= 64) return "C-";
        else if (avg >= 60) return "D+";
        else if (avg >= 55) return "D";
        else if (avg >= 50) return "D-";
        else return "F";
    }

    public void displayInfo() {
        double avg = averageCalculate();
        System.out.println("Student name: " + name);
        System.out.println("Student id: " + id);
        System.out.println("Student average: " + avg);
        System.out.println("Student grade: " + getLetterGrade(avg));
    }
}

class Main {
    public static void main(String[] args) {
        System.out.println("===================================================================");
        System.out.println("============ Welcome to your Student Management System ============");
        System.out.println("===================================================================\n");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of students: ");
        int studentsNum = scanner.nextInt();

        System.out.print("Enter the number of subjects: ");
        int subjectsNum = scanner.nextInt();
        scanner.nextLine();

        ArrayList<Student> students = new ArrayList<>(studentsNum);

        for (int i = 1;i <= studentsNum;i++){
            System.out.print("Enter the name of student " + i + ": ");
            String name = scanner.nextLine();

            System.out.print("Enter the id of student " + i + ": ");
            int id = scanner.nextInt();

            Student student = new Student(name,id);

            for (int j = 1;j <= subjectsNum;j++){
                double subjectGrade;
                while (true){
                    System.out.print("Enter grade " + j + ": ");
                    subjectGrade = scanner.nextDouble();
                    if(subjectGrade>=0 && subjectGrade<=100){
                        break;
                    }
                    else{
                        System.out.println("Invalid grade: " + subjectGrade);
                        System.out.println("Grade should be from 0 to 100...");;
                    }
                }

                student.addGrade(subjectGrade);
            }
            students.add(student);
            scanner.nextLine();
        }
        System.out.println("============== Results ==============");
        for (Student student : students){
            student.displayInfo();
            System.out.println("-------------------------------------");
        }
    }
}