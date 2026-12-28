package infrastructure.repository.db;

import domain.model.StudyPlan;
import domain.repository.StudyPlanRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

public class StudyPlanRepositoryH2
        implements StudyPlanRepository {

    private final Connection connection;

    public StudyPlanRepositoryH2(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void save(StudyPlan studyPlan) {
        String sql = "INSERT INTO study_plan " +
                "(student_email, course_id) VALUES (?, ?)";

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, studyPlan.getStudentEmail());
            statement.setInt(2, studyPlan.getCourseId());

            statement.executeUpdate();

        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Ошибка сохранения плана обучения", e
            );
        }
    }

    @Override
    public List<StudyPlan> findByStudentEmail(String email) {
        List<StudyPlan> result = new ArrayList<>();

        String sql = "SELECT student_email, course_id " +
                "FROM study_plan WHERE student_email = ?";

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, email);

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    StudyPlan studyPlan = new StudyPlan(
                            resultSet.getString("student_email"),
                            resultSet.getInt("course_id")
                    );

                    result.add(studyPlan);
                }
            }

        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Ошибка получения плана обучения", e
            );
        }

        return result;
    }
}