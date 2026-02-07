package com.myfirst.StudentManager.Controller;

import com.myfirst.StudentManager.Service.StudentService;
import com.myfirst.StudentManager.dto.StudentRequest;
import com.myfirst.StudentManager.dto.StudentResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping
    public List<StudentResponse> getAll() {
        return service.getAllStudents();
    }

    @GetMapping("/{id}")
    public StudentResponse getById(@PathVariable Long id) {
        return service.getStudentById(id);
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudentResponse create(@Valid @RequestBody StudentRequest request) {
        return service.createStudent(request);
    }


    @PutMapping("/{id}")
    public StudentResponse update(@Valid @PathVariable @RequestBody Long id, StudentRequest request) {
        return service.updateStudent(id,request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public  void delete (@PathVariable Long id) {
        service.deleteStudent(id);
    }
}