package school.hei.connection.repository;

import school.hei.connection.model.Student;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentRepository {

    private final JdbcTemplate jdbc;

    public StudentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private final RowMapper<Student> mapper = (rs, rowNum) ->
            new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("age")
            );

    public List<Student> findAll() {
        return jdbc.query("SELECT * FROM student", mapper);
    }

    public void save(Student s) {
        jdbc.update("INSERT INTO student(name, age) VALUES(?,?)",
                s.getName(), s.getAge());
    }
}