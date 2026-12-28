package course.internal.infrastructure.database.jdbc;

import course.internal.domain.Course;
import course.internal.domain.CourseRepository;

import org.springframework.stereotype.Repository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.dao.EmptyResultDataAccessException;

import java.util.List;
import java.util.Optional;

@Repository
public class CourseRepositoryJdbcImpl implements CourseRepository {

    private final JdbcTemplate jdbcTemplate;

    public CourseRepositoryJdbcImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Course> rowMapper =
            (rs, rowNum) -> new Course(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("description")
            );

    @Override
    public List<Course> findAll() {
        String sql = "SELECT * FROM course ORDER BY id";

        return jdbcTemplate.query(sql, rowMapper);
    }

    @Override
    public Optional<Course> findById(Integer id) {
        String sql = "SELECT * FROM course WHERE id = ?";

        try {
            Course course = jdbcTemplate.queryForObject(
                    sql, rowMapper, id
            );

            return Optional.ofNullable(course);

        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }

    @Override
    public void save(Course course) {
        String sql =
                "INSERT INTO course (title, description) VALUES (?, ?)";

        jdbcTemplate.update(
                sql,
                course.getTitle(),
                course.getDescription()
        );
    }
}