package com.butterfly.backend.web.Model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import java.time.LocalDateTime;

    @Entity
    @Table(
            name = "comments",
            uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "post_id"})
    )
    public class Comments {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long comment_id;

        private String comment_content;



        @ManyToOne(fetch = FetchType.LAZY, optional = false)
        @JoinColumn(name = "user_id", nullable = false)
        private UserProfile user;

        @ManyToOne(fetch = FetchType.LAZY, optional = false)
        @JoinColumn(name = "post_id", nullable = false)
        private Butterfly_posts post;

        @Column(nullable = false)
        private LocalDateTime commentedAt;




    }








