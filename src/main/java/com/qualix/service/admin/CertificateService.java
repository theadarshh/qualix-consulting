package com.qualix.service.admin;

import com.qualix.entity.Certificate;
import com.qualix.exception.ResourceNotFoundException;
import com.qualix.repository.CertificateRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class CertificateService {

    private final CertificateRepository repo;

    @Value("${app.upload.dir:uploads/certificates}")
    private String uploadDir;

    @Transactional(readOnly = true)
    public List<Certificate> getAll() {
        return repo.findAll(Sort.by("displayOrder"));
    }

    @Transactional(readOnly = true)
    public List<Certificate> getActive() {
        return repo.findByActiveTrueOrderByDisplayOrderAsc();
    }

    @Transactional
    public Certificate create(String title, String description,
                              Integer displayOrder, Boolean active,
                              MultipartFile file) throws IOException {
        String filePath = null;
        String fileType = null;
        String origName = null;

        if (file != null && !file.isEmpty()) {
            String[] result = saveFile(file);
            filePath = result[0];
            fileType = result[1];
            origName = file.getOriginalFilename();
        }

        return repo.save(Certificate.builder()
                .title(title)
                .description(description)
                .filePath(filePath)
                .fileType(fileType)
                .originalFileName(origName)
                .displayOrder(displayOrder != null ? displayOrder : 0)
                .active(active != null ? active : true)
                .build());
    }

    @Transactional
    public Certificate update(Long id, String title, String description,
                              Integer displayOrder, Boolean active,
                              MultipartFile file) throws IOException {
        Certificate cert = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Certificate", "id", id));

        if (title != null)        cert.setTitle(title);
        if (description != null)  cert.setDescription(description);
        if (displayOrder != null) cert.setDisplayOrder(displayOrder);
        if (active != null)       cert.setActive(active);

        if (file != null && !file.isEmpty()) {
            // Delete old file if exists
            if (cert.getFilePath() != null) deleteFile(cert.getFilePath());
            String[] result = saveFile(file);
            cert.setFilePath(result[0]);
            cert.setFileType(result[1]);
            cert.setOriginalFileName(file.getOriginalFilename());
        }

        return repo.save(cert);
    }

    @Transactional
    public void delete(Long id) {
        Certificate cert = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Certificate", "id", id));
        if (cert.getFilePath() != null) deleteFile(cert.getFilePath());
        repo.deleteById(id);
    }

    // ── helpers ──────────────────────────────────────────────────────────

    private String[] saveFile(MultipartFile file) throws IOException {
        Path dir = Paths.get(uploadDir);
        Files.createDirectories(dir);

        String original  = file.getOriginalFilename() != null ? file.getOriginalFilename() : "file";
        String ext       = original.contains(".") ? original.substring(original.lastIndexOf('.')) : "";
        String stored    = UUID.randomUUID().toString() + ext;
        String type      = ext.equalsIgnoreCase(".pdf") ? "pdf" : "image";

        Files.copy(file.getInputStream(), dir.resolve(stored));
        String webPath = "/uploads/certificates/" + stored;
        log.info("Certificate file saved: {}", webPath);
        return new String[]{ webPath, type };
    }

    private void deleteFile(String webPath) {
        try {
            String filename = webPath.substring(webPath.lastIndexOf('/') + 1);
            Path p = Paths.get(uploadDir, filename);
            Files.deleteIfExists(p);
        } catch (IOException e) {
            log.warn("Could not delete file: {}", webPath);
        }
    }
}
