package com.libraymanagement.libraybookmanagement.Controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.web.bind.annotation.*;
import com.libraymanagement.libraybookmanagement.model.Student;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    
    private List<Student> studentlist = new ArrayList<>(Arrays.asList(
        new Student(1L, "Alice", "Johnson", "alice@test.com", "Computer Science", 3.8),
        new Student(2L, "Bob", "Smith", "bob@test.com", "Mathematics", 3.2),
        new Student(3L, "Charlie", "Brown", "charlie@test.com", "Computer Science", 3.5),
        new Student(4L, "Diana", "Prince", "diana@test.com", "Physics", 3.9),
        new Student(5L, "Ethan", "Hunt", "ethan@test.com", "Mathematics", 2.8)
    ));

   
    @GetMapping
    public List<Student> getAllStudents() {
        return studentlist;
    }

    
    @GetMapping("/{studentId}")
    public Student getStudentById(@PathVariable Long studentId) {
        return studentlist.stream()
                .filter(s -> s.getStudentId().equals(studentId))
                .findFirst()
                .orElse(null);
    }

    
    @GetMapping("/major/{major}")
    public List<Student> getStudentsByMajor(@PathVariable String major) {
        return studentlist.stream()
                .filter(s -> s.getMajor().equalsIgnoreCase(major))
                .collect(Collectors.toList());
    }

    
    @GetMapping("/filter")
    public List<Student> filterByGpa(@RequestParam Double gpa) {
        return studentlist.stream()
                .filter(s -> s.getGpa() >= gpa)
                .collect(Collectors.toList());
    }

   
    @PostMapping
    public Student registerStudent(@RequestBody Student newStudent) {
        studentlist.add(newStudent);
        return newStudent;
    }

    
    @PutMapping("/{studentId}")
    public Student updateStudent(@PathVariable Long studentId, @RequestBody Student updatedStudent) {
        for (int i = 0; i < studentlist.size(); i++) {
            if (studentlist.get(i).getStudentId().equals(studentId)) {
                studentlist.set(i, updatedStudent);
                return updatedStudent;
            }
        }
        return null;
    }
}