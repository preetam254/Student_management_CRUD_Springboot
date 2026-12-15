package com.coding.learningRESTAPIs.Repository;

import com.coding.learningRESTAPIs.Entity.student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<student,Long> {

}