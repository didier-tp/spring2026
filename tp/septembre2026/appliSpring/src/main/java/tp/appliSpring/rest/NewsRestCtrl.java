package tp.appliSpring.rest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tp.appliSpring.dto.News;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Map;

@RestController  //component de type pointEntree ApiRest
@RequestMapping(value="/rest/api-bank/v1/news")
@RequiredArgsConstructor
@Slf4j
public class NewsRestCtrl {

    private final Path uploadDir = Paths.get("uploads");

    /*
    either @RequestPart("news") String jsonNews (to process with jackson databind),
    either @RequestPart("news") News news (if application/json mime type is set by client for this part)
      formData.append('news', new Blob([objectAsJsonString] , {type: "application/json"}));
     */

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Map<String, String>> uploadFile(
            /* @RequestParam("...") may be ok with only one part , RequestPart("...") is better for multipart */
            @RequestPart("news") News news,
            @RequestPart("imageFile") /*String imageFile*/ MultipartFile imageFile
        ) {
      log.debug("news="+news);
      log.debug("imageFile="+imageFile.toString());

        if (imageFile.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "File is empty"));
        }

        try {
            if (!Files.exists(uploadDir)) {
                Files.createDirectories(uploadDir);
            }

            // Sanitize filename to prevent path traversal attacks
            String filename = Paths.get(imageFile.getOriginalFilename()).getFileName().toString();
            Path targetPath = uploadDir.resolve(filename);

            Files.copy(imageFile.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);

            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "message", "File uploaded successfully",
                    "filename", filename,
                    "news_title" , news.getTitle()
            ));
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to store file"));
        }

    }


}


/*
spring.servlet.multipart.enabled=true
spring.servlet.multipart.max-file-size=10MB
spring.servlet.multipart.max-request-size=10MB
 */
