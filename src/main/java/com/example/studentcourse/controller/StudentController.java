package com.example.studentcourse.controller;

import com.example.studentcourse.model.Course;
import com.example.studentcourse.model.Student;
import com.example.studentcourse.repository.CourseRepository;
import com.example.studentcourse.repository.StudentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository studentRepo;
    private final CourseRepository courseRepo;

    public StudentController(StudentRepository studentRepo, CourseRepository courseRepo) {
        this.studentRepo = studentRepo;
        this.courseRepo = courseRepo;
    }

    // Create student (can include new courses in payload)
    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        Student saved = studentRepo.save(student);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // Get all
    @GetMapping
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(studentRepo.findAll());
    }

    // Get by id
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return studentRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Assign existing student to existing course
    @PostMapping("/{studentId}/assign/{courseId}")
    public ResponseEntity<?> assignCourse(
            @PathVariable Long studentId,
            @PathVariable Long courseId
    ) {
        Optional<Student> studentOpt = studentRepo.findById(studentId);
        Optional<Course> courseOpt = courseRepo.findById(courseId);

        if (studentOpt.isEmpty() || courseOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student or Course not found");
        }

        Student student = studentOpt.get();
        Course course = courseOpt.get();

        student.addCourse(course);
        studentRepo.save(student); // owning side save

        return ResponseEntity.ok(student);
    }

    // Update student
    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable Long id, @RequestBody Student updated) {
        return studentRepo.findById(id)
                .map(s -> {
                    s.setName(updated.getName());
                    return ResponseEntity.ok(studentRepo.save(s));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        studentRepo.deleteById(id);
        return ResponseEntity.ok("Deleted");
    }
}
