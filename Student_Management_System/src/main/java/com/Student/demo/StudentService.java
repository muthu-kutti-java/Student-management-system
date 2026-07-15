package com.Student.demo;

import com.Student.demo.StudentDatabase.studentdb;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired StudentRepo repository;

    public studentdb create(studentdb studentdb) {
        return repository.save(studentdb);
    }

//    public List<studentdb> getAllStudents() {
//        return repository.findAll();
//    }

    // In StudentService.java
    public Page<studentdb> getAllStudents(Pageable pageable) {
        Pageable forcedPageable = PageRequest.of(pageable.getPageNumber(), 10);
        return repository.findAll(forcedPageable);
    }

    public studentdb update(studentdb studentdb) {
        return repository.save(studentdb);
    }

    public void deleteStudent(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Student not found with id: " + id);
        }
        repository.deleteById(id);
    }

    public studentdb getStudentById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public studentdb updateStudent(studentdb student) {
        // save() performs an update if the ID exists
        return repository.save(student);
    }

    public Page<studentdb> findPaginated(int page, int size, String keyword) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findPaginated'");
    }
}
