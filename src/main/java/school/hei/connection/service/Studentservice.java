package school.hei.connection.service;

import school.hei.connection.model.Student;
import school.hei.connection.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Studentservice {

    private final StudentRepository repo;

    public Studentservice(StudentRepository repo) {
        this.repo = repo;
    }

    public List<Student> getAll() {
        return repo.findAll();
    }

    public void add(Student s) {
        repo.save(s);
    }
}

