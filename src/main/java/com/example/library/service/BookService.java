package com.example.library.service;

import com.example.library.dto.BookCreateDTO;
import com.example.library.dto.BookUpdateStockDTO;
import com.example.library.exception.ResourceNotFoundException;
import com.example.library.model.Book;
import com.example.library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class BookService {

    private final BookRepository bookRepository;

    // Lấy từ application.properties: app.upload.dir=uploads
    @Value("${app.upload.dir}")
    private String uploadDir;

    @Autowired
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    /**
     * ✅ createBook — nghiệp vụ cốt lõi:
     * 1. Nếu có coverImage -> lưu file vào thư mục uploads/ (local, KHÔNG lưu vào DB)
     * 2. Sinh tên file DUY NHẤT (tránh trùng tên khi nhiều sách upload ảnh cùng tên gốc)
     * 3. Gán tên file đó vào coverUrl
     * 4. Lưu Book vào Database
     */
    public Book createBook(BookCreateDTO req) throws IOException {
        String coverUrl = null;

        MultipartFile coverImage = req.getCoverImage();
        if (coverImage != null && !coverImage.isEmpty()) {
            coverUrl = saveFileToLocal(coverImage);
        }

        Book book = new Book(req.getTitle(), req.getAuthor(), req.getStock(), coverUrl);
        return bookRepository.save(book);
    }

    /**
     * Lưu file vật lý vào thư mục uploads/ (tạo thư mục nếu chưa tồn tại),
     * trả về tên file đã lưu để gán vào cột coverUrl.
     */
    private String saveFileToLocal(MultipartFile file) throws IOException {
        // Tạo thư mục uploads/ nếu chưa tồn tại
        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        // Sinh tên file duy nhất: UUID + tên gốc, tránh ghi đè file trùng tên
        String originalFilename = StringUtils.cleanPath(file.getOriginalFilename());
        String uniqueFilename = UUID.randomUUID() + "_" + originalFilename;

        Path targetPath = uploadPath.resolve(uniqueFilename);
        Files.copy(file.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);

        // Chỉ lưu TÊN FILE (hoặc đường dẫn tương đối) vào DB, không lưu file gốc/binary vào DB
        return uniqueFilename;
    }

    /**
     * ✅ updateBook — cập nhật MỘT PHẦN (chỉ field stock), theo đúng tinh thần PATCH.
     * 1. Tìm Book theo id (Managed entity) -> nếu không thấy, ném ResourceNotFoundException
     * 2. Chỉ set lại field stock, các field khác (title, author, coverUrl) giữ nguyên
     * 3. Lưu lại
     */
    public Book updateBook(Long id, BookUpdateStockDTO req) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Không tìm thấy sách với id = " + id));

        book.setStock(req.getStock());

        return bookRepository.save(book);
    }

    /**
     * ✅ findBookById — dùng cho API GET /api/books/{id}.
     * Nếu không tìm thấy, ném ResourceNotFoundException, được GlobalExceptionHandler
     * (@RestControllerAdvice) bắt và chuyển thành HTTP 404 với JSON đẹp.
     */
    public Book findBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Không tìm thấy sách với id = " + id));
    }
}
