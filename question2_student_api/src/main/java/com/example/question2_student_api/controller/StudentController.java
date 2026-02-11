package com.example.question2_student_api.controller;

import com.example.question2_student_api.model.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private List<Student> students = new ArrayList<>();

    public StudentController() {

        students.add(new Student(1L, "Alice", "Brown",
                "alice@gmail.com", "Computer Science", 3.8));

        students.add(new Student(2L, "Bob", "Smith",
                "bob@gmail.com", "Information Technology", 3.2));

        students.add(new Student(3L, "Claire", "Jones",
                "claire@gmail.com", "Computer Science", 3.6));

        students.add(new Student(4L, "David", "Lee",
                "david@gmail.com", "Business", 2.9));

        students.add(new Student(5L, "Emma", "White",
                "emma@gmail.com", "Computer Science", 3.4));
    }

    // ---------------------------------
    // GET /api/students
    // ---------------------------------
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(students);
    }

    // ---------------------------------
    // GET /api/students/{studentId}
    // ---------------------------------
    @GetMapping("/{studentId:[0-9]+}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long studentId) {

        for (Student s : students) {
            if (s.getStudentId().equals(studentId)) {
                return ResponseEntity.ok(s);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // ---------------------------------
    // GET /api/students/major/{major}
    // ---------------------------------
    @GetMapping("/major/{major}")
    public ResponseEntity<List<Student>> getStudentsByMajor(@PathVariable String major) {

        List<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getMajor().equalsIgnoreCase(major)) {
                result.add(s);
            }
        }

        return ResponseEntity.ok(result);
    }

    // ---------------------------------
    // GET /api/students/filter?gpa=3.5
    // ---------------------------------
    @GetMapping("/filter")
    public ResponseEntity<List<Student>> filterByGpa(@RequestParam Double gpa) {

        List<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getGpa() >= gpa) {
                result.add(s);
            }
        }

        return ResponseEntity.ok(result);
    }

    // ---------------------------------
    // POST /api/students
    // ---------------------------------
    @PostMapping
    public ResponseEntity<Student> addStudent(@RequestBody Student student) {

        students.add(student);

        return new ResponseEntity<>(student, HttpStatus.CREATED);
    }

    // ---------------------------------
    // PUT /api/students/{studentId}
    // ---------------------------------
    @PutMapping("/{studentId}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable Long studentId,
            @RequestBody Student updatedStudent) {

        for (Student s : students) {
            if (s.getStudentId().equals(studentId)) {

                s.setFirstName(updatedStudent.getFirstName());
                s.setLastName(updatedStudent.getLastName());
                s.setEmail(updatedStudent.getEmail());
                s.setMajor(updatedStudent.getMajor());
                s.setGpa(updatedStudent.getGpa());

                return ResponseEntity.ok(s);
            }
        }

        return ResponseEntity.notFound().build();
    }
}
