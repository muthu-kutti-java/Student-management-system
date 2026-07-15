package com.Student.demo;

import com.Student.demo.StudentDatabase.studentdb;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepo extends JpaRepository<studentdb,Long> {

}
