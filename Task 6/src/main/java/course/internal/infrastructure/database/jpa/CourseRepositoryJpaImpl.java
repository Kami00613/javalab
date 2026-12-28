package course.internal.infrastructure.database.jpa;

import course.internal.domain.Course;
import course.internal.domain.CourseRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public class CourseRepositoryJpaImpl implements CourseRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @Transactional
    public void save(Course course) {
        entityManager.persist(course);
    }

    @Override
    public List<Course> findAll() {
        return entityManager.createQuery(
                "SELECT c FROM Course c ORDER BY c.id",
                Course.class
        ).getResultList();
    }

    @Override
    public Optional<Course> findById(Integer id) {
        return Optional.ofNullable(
                entityManager.find(Course.class, id)
        );
    }
}
