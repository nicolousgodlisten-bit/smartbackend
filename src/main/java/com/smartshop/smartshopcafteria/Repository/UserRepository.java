package com.smartshop.smartshopcafteria.Repository;

import com.smartshop.smartshopcafteria.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
    public interface UserRepository
            extends JpaRepository<User,Long>{
    Optional<UserRepository> findByUsername(String username);

    Boolean existsByEmail(String email);
}
