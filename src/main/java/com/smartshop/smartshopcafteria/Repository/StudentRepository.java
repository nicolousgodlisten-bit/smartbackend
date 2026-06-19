package com.smartshop.smartshopcafteria.Repository;

import com.smartshop.smartshopcafteria.Entity.Students;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
    public interface StudentRepository
     extends JpaRepository<Students,Long>{

    Optional<Students> findByStudentName(String studentName);

    Optional<Students> findByRegistrationNumber(String registrationNumber);

}