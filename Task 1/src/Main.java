import repository.StudentRepository;
import repository.StudentRepositoryInMemoryImpl;

import repository.CourseRepository;
import repository.CourseRepositoryInMemoryImpl;

import repository.StudyPlanRepository;
import repository.StudyPlanRepositoryInMemoryImpl;

import service.StudyPlanService;
import view.ConsoleView;

public class Main {

    public static void main(String[] args) {

        StudentRepository studentRepository =
                new StudentRepositoryInMemoryImpl();

        CourseRepository courseRepository =
                new CourseRepositoryInMemoryImpl();

        StudyPlanRepository studyPlanRepository =
                new StudyPlanRepositoryInMemoryImpl();

        StudyPlanService studyPlanService =
                new StudyPlanService(
                        studentRepository,
                        courseRepository,
                        studyPlanRepository
                );

        ConsoleView consoleView = new ConsoleView(
                studyPlanService,
                "student@example.com"
        );

        consoleView.run();
    }
}