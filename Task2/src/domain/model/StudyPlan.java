package domain.model;

public class StudyPlan {
    private final String studentEmail;
    private final int courseId;

    public StudyPlan(String studentEmail, int courseId) {
        this.studentEmail = studentEmail;
        this.courseId = courseId;
    }

    public String getStudentEmail() {
        return studentEmail;
    }

    public int getCourseId() {
        return courseId;
    }
}