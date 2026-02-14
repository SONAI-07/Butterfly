package com.butterfly.backend.web.Model;

import com.butterfly.backend.web.dto.MediaType;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Entity
@Table (name = "post_media")


    public class PostMedia {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @ManyToOne(fetch = FetchType.LAZY, optional = false)
        @JoinColumn(name = "post_id", nullable = false)
        @JsonIgnore
        private Butterfly_posts post;

        @Enumerated(EnumType.STRING)
        @Column(nullable = false)
        private MediaType mediaType;  // IMAGE or VIDEO

        @Column(nullable = false)
        private String filePath;

        private Long fileSize;


 }










