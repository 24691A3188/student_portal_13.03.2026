package mits.student_portal_backend;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Student_Repo extends JpaRepository<Student,Long> {
   Student findByEmail(String email);
}
