package com.smartshop.smartshopcafteria.Repository;

import com.smartshop.smartshopcafteria.Entity.User;
import com.smartshop.smartshopcafteria.Entity.VerficationToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;


@Repository
public interface VerificationRepository
        extends JpaRepository<VerficationToken, Long> {

    Optional<VerficationToken> findByToken(String token);

    Optional<VerficationToken> findByUser(User user);
}


