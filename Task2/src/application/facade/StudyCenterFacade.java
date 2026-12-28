package application.facade;

import application.usecase.AddCourseToPlanUseCase;
import application.usecase.GetAllCoursesUseCase;
import application.usecase.GetStudentPlanUseCase;

import domain.model.Course;

import java.util.List;

public class StudyCenterFacade {

    private final AddCourseToPlanUseCase addCourseToPlan;
    private final GetAllCoursesUseCase getAllCourses;
    private final GetStudentPlanUseCase getStudentPlan;

    public StudyCenterFacade(
            AddCourseToPlanUseCase addCourseToPlan,
            GetAllCoursesUseCase getAllCourses,
            GetStudentPlanUseCase getStudentPlan
    ) {
        this.addCourseToPlan = addCourseToPlan;
        this.getAllCourses = getAllCourses;
        this.getStudentPlan = getStudentPlan;
    }

    public void addCourse(String email, int courseId) {
        addCourseToPlan.execute(email, courseId);
    }

    public List<Course> getAllCourses() {
        return getAllCourses.execute();
    }

    public List<Course> getStudentPlan(String email) {
        return getStudentPlan.execute(email);
    }
}