package com.booksreview.brev.repositories;

import com.booksreview.brev.models.User;
import jakarta.validation.constraints.Size;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AuthRepository extends JpaRepository<User, Long> {
//    Object findByUsername(@Size(min = 4, message = "Username is mandatory, minimal 4 chars.") String username);

    Optional<User> findByUsername(@Size(min = 4, message = "Username is mandatory, minimal 4 chars.") String username);

    void deleteByUsername(String username);

    boolean existsByUsername(@Size(min = 4, message = "Username is mandatory, minimal 4 chars.") String username);
}
