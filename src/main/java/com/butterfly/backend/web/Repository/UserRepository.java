package com.butterfly.backend.web.Repository;


import java.util.Optional;
import com.butterfly.backend.web.Model.UserProfile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository <UserProfile, Long> {


    Optional<UserProfile> findByUsername(String username);

    // Paginated fetch of users (used by GET /api/users)
    Page<UserProfile> findAll(Pageable pageable);

    // Check existence helpers (useful in service layer)
    boolean existsByEmail(String email);

    boolean existsByUsername(String username);


}




