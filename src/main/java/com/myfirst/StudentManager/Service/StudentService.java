package com.myfirst.StudentManager.Service;
import com.myfirst.StudentManager.dto.StudentRequest;
import com.myfirst.StudentManager.dto.StudentResponse;
import java.util.List;


public interface StudentService {

    List<StudentResponse> getAllStudents();

    StudentResponse getStudentById (Long id);

    StudentResponse createStudent (StudentRequest request);

    StudentResponse updateStudent (Long id, StudentRequest request);

    void deleteStudent (Long id);
}