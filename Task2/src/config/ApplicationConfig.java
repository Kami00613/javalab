package config;

import application.facade.StudyCenterFacade;
import application.usecase.AddCourseToPlanUseCase;
import application.usecase.GetAllCoursesUseCase;
import application.usecase.GetStudentPlanUseCase;

import domain.repository.StudentRepository;
import domain.repository.CourseRepository;
import domain.repository.StudyPlanRepository;

import infrastructure.repository.memory.StudentRepositoryInMemoryImpl;
import infrastructure.repository.memory.CourseRepositoryInMemoryImpl;
import infrastructure.repository.memory.StudyPlanRepositoryInMemoryImpl;
import infrastructure.repository.db.StudyPlanRepositoryH2;

import presentation.console.ConsoleView;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ApplicationConfig implements AutoCloseable {

    private Connection connection;

    public ConsoleView build() throws SQLException {

        StudentRepository studentRepository =
                new StudentRepositoryInMemoryImpl();

        CourseRepository courseRepository =
                new CourseRepositoryInMemoryImpl();

        StudyPlanRepository studyPlanRepository =
                createH2Repository();

        AddCourseToPlanUseCase addCourseToPlan =
                new AddCourseToPlanUseCase(
                        studentRepository,
                        courseRepository,
                        studyPlanRepository
                );

        GetAllCoursesUseCase getAllCourses =
                new GetAllCoursesUseCase(courseRepository);

        GetStudentPlanUseCase getStudentPlan =
                new GetStudentPlanUseCase(
                        studentRepository,
                        courseRepository,
                        studyPlanRepository
                );

        StudyCenterFacade facade =
                new StudyCenterFacade(
                        addCourseToPlan,
                        getAllCourses,
                        getStudentPlan
                );

        return new ConsoleView(
                facade, "student@example.com"
        );
    }

    private StudyPlanRepository createH2Repository()
            throws SQLException {

        connection = DriverManager.getConnection(
                "jdbc:h2:./study_center", "sa", ""
        );

        String sql = "CREATE TABLE IF NOT EXISTS study_plan (" +
                "student_email VARCHAR(255) NOT NULL, " +
                "course_id INT NOT NULL, " +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                "PRIMARY KEY (student_email, course_id)" +
                ")";

        try (Statement statement = connection.createStatement()) {
            statement.executeUpdate(sql);
        }

        return new StudyPlanRepositoryH2(connection);
    }

    @Override
    public void close() throws SQLException {
        if (connection != null) {
            connection.close();
        }
    }
}