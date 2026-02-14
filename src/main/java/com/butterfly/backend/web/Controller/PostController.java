package com.butterfly.backend.web.Controller;


import com.butterfly.backend.web.Services.PostService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;



 @RestController
 @RequestMapping("/api/posts")


 public class PostController {

     private final PostService postService;

     public PostController(PostService postService) {
         this.postService = postService;
     }

     @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
     public ResponseEntity<?> createPost(
             @RequestPart("PostType") String PostType, // Use @RequestPart and lowercase p
             @RequestPart(value = "files", required = false) List<MultipartFile> files,
             Authentication authentication
     ) throws IOException {

         return ResponseEntity.ok(
                 postService.createPost(
                         authentication.getName(),
                         PostType,
                         files
                 )
         );
     }
 }




