package infrastructure.repository.memory;

import domain.model.StudyPlan;
import domain.repository.StudyPlanRepository;

import java.util.ArrayList;
import java.util.List;

public class StudyPlanRepositoryInMemoryImpl
        implements StudyPlanRepository {

    private final List<StudyPlan> studyPlans =
            new ArrayList<>();

    @Override
    public void save(StudyPlan studyPlan) {
        studyPlans.add(studyPlan);
    }

    @Override
    public List<StudyPlan> findByStudentEmail(String email) {
        List<StudyPlan> result = new ArrayList<>();

        for (StudyPlan studyPlan : studyPlans) {
            if (studyPlan.getStudentEmail().equals(email)) {
                result.add(studyPlan);
            }
        }

        return result;
    }
}