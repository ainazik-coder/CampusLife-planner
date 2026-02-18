public class Task03 {
    private Task01 course;
    private int minutes;
    public Task03(Task01 course, int minutes) {
        this.course = course;
        this.minutes = minutes;
    }
    public Task01 getCourse() {
        return course;
    }
    public int getMinutes() {
        return minutes;
    }

    public double hours() {
        return minutes / 60.0;
    }
    @Override
    public String toString() {
        return "StudySession{course='" + course.getName() +
                "', minutes=" + minutes + "}";
    }
}