import java.util.ArrayList;

public class CampusLifeApp {
    public static void main(String[] args) {
        Course oop = new Course("OOP","Dr.lee",6);
        Course math = new Course("discrete math", "prof. Smith", 3);
        Course english = new Course("english", "Ms. Johnson", 2);

        ArrayList<Course> courses = new ArrayList<>();
        courses.add(oop); courses.add(math); courses.add(english);

        ArrayList<AssignmentTask> tasks = new ArrayList<>();
        tasks.add(new AssignmentTask("lab2", oop, 3, 1)); // Срочное
        tasks.add(new AssignmentTask("quiz 1", math, 2, 5));
        tasks.add(new AssignmentTask("essay", english, 4, 2)); // Срочное
        tasks.add(new AssignmentTask("project setup", oop, 5, 10));

        ArrayList<StudySession> sessions = new ArrayList<>();
        sessions.add(new StudySession(oop, 90));
        sessions.add(new StudySession(math, 60));
        sessions.add(new StudySession(oop, 45));


        System.out.println("список");
        for (Course c : courses) System.out.println(c);

        System.out.println("\nзадания");
        int totalHoursRemaining = 0;
        for (AssignmentTask t : tasks) {
            String urgentStatus = t.isUrgent() ? " [срочно]" : "";
            System.out.println(t + urgentStatus);
            if (!t.isCompleted()) {
                totalHoursRemaining += t.getEstimatedHours();
            }
        }

        System.out.println("\nчасов осталось: " + totalHoursRemaining);

        System.out.println("\nвремя обучения по курсам");
        for (Course c : courses) {
            double totalHours = 0;
            for (StudySession s : sessions) {
                if (s.getCourse().getName().equals(c.getName())) {
                    totalHours += s.hours();
                }
            }
            System.out.println(c.getName() + ": " + totalHours + " ч.");
        }

        System.out.println("\nобн задания");
        tasks.get(0).markCompleted();
        System.out.println("обновленные: " + tasks.get(0));

        int newTotalHours = 0;
        for (AssignmentTask t : tasks) {
            if (!t.isCompleted()) newTotalHours += t.getEstimatedHours();
        }
        System.out.println("новое общее время: " + newTotalHours);
    }
}