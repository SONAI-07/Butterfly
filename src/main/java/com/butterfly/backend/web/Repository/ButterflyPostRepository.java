package com.butterfly.backend.web.Repository;

import com.butterfly.backend.web.Model.Butterfly_posts;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface ButterflyPostRepository extends JpaRepository <Butterfly_posts,Long>

{

    Page <Butterfly_posts> findBypostId (
            Long userId,
            Pageable pageable
    );
}





