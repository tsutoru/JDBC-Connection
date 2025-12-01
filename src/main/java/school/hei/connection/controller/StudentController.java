package school.hei.connection.controller;

import school.hei.connection.model.Student;
import school.hei.connection.service.Studentservice;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final Studentservice service;

    public StudentController(Studentservice service) {
        this.service = service;
    }

    @GetMapping
    public List<Student> all() {
        return service.getAll();
    }

    @PostMapping
    public String add(@RequestBody Student s) {
        service.add(s);
        return "Student created";
    }
}
