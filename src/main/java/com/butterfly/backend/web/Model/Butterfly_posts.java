package com.butterfly.backend.web.Model;
import com.butterfly.backend.web.dto.PostType;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.Entity;
import org.hibernate.annotations.CreationTimestamp;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


@Getter
@Setter
@Entity
@Table(name = "Butterfly_posts")

public class Butterfly_posts {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long postId;

    private float likes_count;

    private float comments_count;

    private String hashtag;

    @CreationTimestamp
    private Date post_created_at;


    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "butterfly_UserId", nullable = false)
    @JsonIgnoreProperties({"posts", "password", "handler", "hibernateLazyInitializer"})
    private UserProfile Author;


    @OneToMany(mappedBy = "post", orphanRemoval = true)
    @JsonIgnore
    private List<Likes> likes = new ArrayList<>();

    @OneToMany(mappedBy = "post", orphanRemoval = true)
    @JsonIgnore
    private List<Comments> comments = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PostType postType; // TEXT, IMAGE, VIDEO, MIXED

    @OneToMany(mappedBy = "post", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PostMedia> mediaList = new ArrayList<>();

}
