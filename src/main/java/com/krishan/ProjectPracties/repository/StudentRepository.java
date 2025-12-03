package com.krishan.ProjectPracties.repository;

import com.krishan.ProjectPracties.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository <Student,Long>{
}
