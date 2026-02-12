package com.myfirst.StudentManager.Service;
import com.myfirst.StudentManager.Exception.StudentNotFoundException;
import com.myfirst.StudentManager.Models.Student;
import com.myfirst.StudentManager.Repository.StudentRepository;
import com.myfirst.StudentManager.dto.StudentRequest;
import com.myfirst.StudentManager.dto.StudentResponse;
import jakarta.transaction.Transactional;
import jakarta.validation.constraints.NotNull;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;

    public StudentServiceImpl(StudentRepository repository) {
        this.repository = repository;
    }


    @Override
    public Page<@NonNull StudentResponse> getAllStudents(@NonNull Pageable pageable) {
        return repository.findAll(pageable)
                .map(this::MapToResponse);
    }


    @Override
    public StudentResponse getStudentById (Long id) {
        Student student = repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
        return MapToResponse(student);
    }


    @Override
    public StudentResponse createStudent(StudentRequest request) {
        if (repository.existsByEmail(request.getEmail()))
            throw new IllegalArgumentException("email already exists");

        Student student = new Student();
        student.setFirstName(request.getFirstName());
        student.setLastName(request.getLastName());
        student.setEmail(request.getEmail());
        student.setEnrollmentDate(request.getEnrollmentDate());

        return MapToResponse(student);
    }

    @Override
    public StudentResponse updateStudent(Long id, StudentRequest request) {
        Student student = repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));

        student.setFirstName(request.getFirstName());
        student.setLastName(request.getLastName());
        student.setEmail(request.getEmail());
        student.setEnrollmentDate(request.getEnrollmentDate());

        return MapToResponse(student);
    }


    @Override
    public void deleteStudent(Long id) {
        if (!repository.existsById(id)) {
            throw new StudentNotFoundException(id);
        }

        repository.deleteById(id);
    }


    @NonNull
    private StudentResponse MapToResponse(Student student) {
        StudentResponse response = new StudentResponse();
        response.setId(student.getId());
        response.setFirstName(student.getFirstName());
        response.setLastName(student.getLastName());
        response.setEmail(student.getEmail());
        response.setEnrollmentDate(student.getEnrollmentDate());
        return response;

    }
}