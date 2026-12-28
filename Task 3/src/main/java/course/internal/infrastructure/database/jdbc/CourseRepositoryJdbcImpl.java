package course.internal.infrastructure.database.jdbc;

import course.internal.domain.CourseRepository;
import course.internal.domain.Course;

import org.springframework.stereotype.Component;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.dao.EmptyResultDataAccessException;

import java.util.List;

@Component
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
    public Course findById(Integer id) {
        String sql = "SELECT * FROM course WHERE id = ?";

        try {
            return jdbcTemplate.queryForObject(sql, rowMapper, id);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }
}


