package com.butterfly.backend.web.Services;


import com.butterfly.backend.web.Model.Butterfly_posts;
import com.butterfly.backend.web.Model.PostMedia;
import com.butterfly.backend.web.dto.MediaType;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;




@Service
public class FileStorageService
{

      // Using "user.dir" ensures it stays inside your IntelliJ project folder
        private final Path root = Paths.get(System.getProperty("user.dir"), "uploads").toAbsolutePath().normalize();

        @PostConstruct
        public void init() {
            try {
                // This will create the folder automatically when you start the app
                Files.createDirectories(root);
                System.out.println("Uploads directory initialized at: " + root);
            } catch (IOException e) {
                throw new RuntimeException("Could not create upload folder!", e);
            }
        }




    public PostMedia store(MultipartFile file, Butterfly_posts post) throws IOException {
        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null) throw new IOException("Filename is null");

        String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
        String filename = UUID.randomUUID().toString() + extension;

        // Decide folder based on type
        String subFolder = file.getContentType() != null && file.getContentType().startsWith("video")
                ? "videos" : "images";

        Path targetDir = root.resolve(subFolder);

        // Ensure the specific subfolder exists
        Files.createDirectories(targetDir);

        Path filePath = targetDir.resolve(filename);
        Files.copy(file.getInputStream(), filePath);

        PostMedia media = new PostMedia();
        media.setPost(post);
        // Store the relative path or just the filename in the DB
        // (Better for moving the app later)
        media.setFilePath(subFolder + "/" + filename);
        media.setFileSize(file.getSize());
        // Replace the crashing line 65 with this:
        String contentType = file.getContentType();
        if (contentType != null && contentType.startsWith("video")) {
            media.setMediaType(MediaType.VIDEO);
        } else {
            // This will now safely handle "image/avif", "image/png", etc.
            media.setMediaType(MediaType.IMAGE);
        }
        return media;


    }


}
