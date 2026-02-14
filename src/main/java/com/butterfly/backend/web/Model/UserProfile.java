package com.butterfly.backend.web.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.Entity;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "user_profiles")


public class UserProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name ="butterfly_UserId")
    private Long butterflyUserId;


    @Column (name ="User-name" , nullable=false)
    private String username;

    @Column (name ="passkey" , nullable=false, length=255)
    private String password;

    @Column (name ="recovery_number" , nullable=false , length=10)
    private float Phone_Number;

    private String email;

    private float total_followers;

    private float total_following;

    private float total_posts;

   private Date created_at;


    @OneToMany(mappedBy = "Author", cascade = CascadeType.ALL, orphanRemoval = true)
    private List <Butterfly_posts> posts = new ArrayList<>();

    @OneToMany(mappedBy = "user", orphanRemoval = true)
    private List <Likes> likes = new ArrayList<>();

    @OneToMany(mappedBy= "user",orphanRemoval = true)
    private List <Comments> comments = new ArrayList<>();



}
