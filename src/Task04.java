import java.util.ArrayList;
public class Task04 {
    public static void main(String[] args) {

        Task01 oop = new Task01("OOP", "Dr. Lee", 6);
        Task01 discrete = new Task01("Discrete Math", "Dr. Kim", 5);
        Task01 english = new Task01("English", "Ms. Brown", 3);

        ArrayList<Task01> courses = new ArrayList<>();
        courses.add(oop);
        courses.add(discrete);
        courses.add(english);

        Task02 a1 = new Task02("Lab 1", oop, 3, 1);
        Task02 a2 = new Task02("Project", oop, 10, 5);
        Task02 a3 = new Task02("HW 3", discrete, 4, 2);
        Task02 a4 = new Task02("Essay", english, 5, 7);
        Task02 a5 = new Task02("Quiz Prep", discrete, 2, 0);

        ArrayList<Task02> assignments = new ArrayList<>();
        assignments.add(a1);
        assignments.add(a2);
        assignments.add(a3);
        assignments.add(a4);
        assignments.add(a5);

        Task03 s1 = new Task03(oop, 90);
        Task03 s2 = new Task03(discrete, 60);
        Task03 s3 = new Task03(oop, 120);
        Task03 s4 = new Task03(english, 45);
        ArrayList<Task03> sessions = new ArrayList<>();

        sessions.add(s1);
        sessions.add(s2);
        sessions.add(s3);
        sessions.add(s4);
        System.out.println("COURSES");
        for (Task01 c : courses) {
            System.out.println(c);
        }
        System.out.println();
        System.out.println("ASSIGNMENTS");
        for (Task02 a : assignments) {
            if (a.isUrgent()) {
                System.out.println(a + " URGENT");
            } else {
                System.out.println(a);
            }
        }
        int totalRemaining = 0;
        for (Task02 a : assignments) {
            if (!a.isCompleted()) {
                totalRemaining += a.getEstimatedHours();
            }
        }
        System.out.println();
        System.out.println("Total remaining estimated hours: " + totalRemaining);
        System.out.println();
        System.out.println("TOTAL STUDY HOURS PER COURSE");

        for (Task01 c : courses) {
            double totalHours = 0;

            for (Task03 s : sessions) {
                if (s.getCourse().getName().equals(c.getName())) {
                    totalHours += s.hours();
                }
            }

            System.out.println(c.getName() + ": " + totalHours + " hours");
        }
        a1.markCompleted();
        System.out.println();
        System.out.println("Updated assignment:");
        System.out.println(a1);
        totalRemaining = 0;
        for (Task02 a : assignments) {
            if (!a.isCompleted()) {
                totalRemaining += a.getEstimatedHours();
            }
        }
        System.out.println("New remaining estimated hours: " + totalRemaining);
    }
}