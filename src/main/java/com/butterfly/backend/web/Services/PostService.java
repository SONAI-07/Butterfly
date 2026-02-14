package com.butterfly.backend.web.Services;


import com.butterfly.backend.web.Model.Butterfly_posts;
import com.butterfly.backend.web.Model.PostMedia;
import com.butterfly.backend.web.Model.UserProfile;
import com.butterfly.backend.web.Repository.ButterflyPostRepository;
import com.butterfly.backend.web.Repository.PostMediaRepository;
import com.butterfly.backend.web.Repository.UserRepository;
import com.butterfly.backend.web.dto.PostType;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;



@Service
@RequiredArgsConstructor
public class PostService {


    private final ButterflyPostRepository postRepo;
    private final PostMediaRepository mediaRepo;
    private final FileStorageService fileStorageService;
    private final UserRepository userRepository;

    @Transactional
    public Butterfly_posts createPost(
            String username,
            String postType,
            List<MultipartFile> files
    ) throws IOException {

        System.out.println("Principal from JWT: " + username);

        UserProfile user =
                userRepository.findByUsername(username)
                        .orElseThrow();


        Butterfly_posts post = new Butterfly_posts();
        post.setAuthor(user);

        if (postType != null) {
            post.setPostType(PostType.valueOf(postType.toUpperCase()));
        } else {

            post.setPostType(PostType.TEXT);
        }
        postRepo.save(post);

        if (files != null) {
            for (MultipartFile file : files) {
                PostMedia media =
                        fileStorageService.store(file, post);
                mediaRepo.save(media);
            }
        }

        return post;

    }

}