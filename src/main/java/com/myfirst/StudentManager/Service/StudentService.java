package com.myfirst.StudentManager.Service;
import com.myfirst.StudentManager.dto.StudentRequest;
import com.myfirst.StudentManager.dto.StudentResponse;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;


public interface StudentService {

    Page<@NonNull StudentResponse> getAllStudents(@NonNull Pageable pageable);

    StudentResponse getStudentById (Long id);

    StudentResponse createStudent (StudentRequest request);

    StudentResponse updateStudent (Long id, StudentRequest request);

    void deleteStudent (Long id);
}