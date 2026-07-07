package com.mylifeportfolio.mylife_portfolio.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.UUID;

@Service
public class FileUploadService {

    // IMPORTANT: this MUST be an absolute path. MultipartFile#transferTo(File)
    // resolves a *relative* File against the servlet container's own internal
    // temp work directory (e.g. .../tomcat.8080.xxx/work/Tomcat/localhost/ROOT/...)
    // instead of the application's working directory. Since that internal temp
    // folder never has our "uploads/profile" subfolder created in it, every
    // upload failed with a FileNotFoundException even though mkdirs() had
    // already succeeded elsewhere. Anchoring to an absolute path fixes this
    // for every upload endpoint (profile photo, certificates, assets, gallery).
    private final String uploadRoot =
            System.getProperty("user.dir") + File.separator + "uploads" + File.separator;

    /**
     * Stores a file under {app-dir}/uploads/{subDir}/ with a UUID-prefixed,
     * sanitized filename (so the caller's original filename can never be used
     * for path traversal) and returns the relative path that can be served
     * back (e.g. "profile/abc123_photo.png").
     */
    public String uploadFile(MultipartFile file, String subDir) throws IOException {

        File directory = new File(uploadRoot + subDir + File.separator).getAbsoluteFile();

        if (!directory.exists() && !directory.mkdirs()) {
            throw new IOException("Could not create upload directory: " + directory);
        }

        String original = file.getOriginalFilename() == null ? "file" : file.getOriginalFilename();
        // Strip any path info and keep only a safe filename
        String safeName = Path.of(original).getFileName().toString().replaceAll("[^a-zA-Z0-9._-]", "_");

        String fileName = UUID.randomUUID() + "_" + safeName;

        File destination = new File(directory, fileName).getAbsoluteFile();
        file.transferTo(destination);

        return subDir + "/" + fileName;
    }

    // Backwards-compatible helper used by profile photo uploads.
    public String uploadPhoto(MultipartFile file) throws IOException {
        return uploadFile(file, "profile");
    }
}
