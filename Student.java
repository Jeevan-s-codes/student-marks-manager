public class Student {
    private String name;
    private double[] marks;

    public Student(String name, double[] marks) {
        this.name = name;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public double calculateTotal() {
        double total = 0;
        for (double mark : marks) {
            total += mark;
        }
        return total;
    }

    public double calculateAverage() {
        return calculateTotal() / marks.length;
    }

    public String getGrade() {
        double avg = calculateAverage();
        if (avg >= 90) {
            return "Grade A (Outstanding)";
        } else if (avg >= 75) {
            return "Grade B (Very Good)";
        } else if (avg >= 60) {
            return "Grade C (Good)";
        } else if (avg >= 40) {
            return "Grade D (Pass)";
        } else {
            return "Grade F (Needs Improvement)";
        }
    }

    public void displayReport() {
        System.out.println("\n--- STUDENT RESULT SUMMARY ---");
        System.out.println("Student Name : " + name);
        System.out.printf("Total Marks  : %.2f / 300.00%n", calculateTotal());
        System.out.printf("Average      : %.2f%%%n", calculateAverage());
        System.out.println("Final Grade  : " + getGrade());
        System.out.println("------------------------------");
    }
}