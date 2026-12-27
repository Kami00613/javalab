package repository;

import entities.StudyPlan;
import java.util.List;

public interface StudyPlanRepository {
    void save(StudyPlan studyPlan);

    List<StudyPlan> findByStudentEmail(String email);
}
