package com.example.library.controller;

import com.example.library.dto.BookCreateDTO;
import com.example.library.dto.BookUpdateStockDTO;
import com.example.library.model.Book;
import com.example.library.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    @Autowired
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    /**
     * POST /api/books
     *
     * Content-Type: multipart/form-data — dùng @ModelAttribute (không phải @RequestBody)
     * vì cần nhận cả field text (title, author, stock) LẪN file (coverImage) cùng lúc,
     * đúng như đã phân tích ở các bài trước về sự khác biệt 2 cơ chế mapping.
     */
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Book> createBook(@Valid @ModelAttribute BookCreateDTO req) throws IOException {
        Book created = bookService.createBook(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * PATCH /api/books/update/{id}
     *
     * @RequestBody: nhận JSON đơn giản (chỉ có field "stock"), đúng chuẩn Content-Type: application/json
     * @Valid: kích hoạt @NotNull + @Min(0) đã khai báo trên BookUpdateStockDTO.
     *
     * Dùng PATCH (không phải PUT) vì đây là cập nhật MỘT PHẦN dữ liệu (chỉ stock),
     * không thay thế toàn bộ resource như PUT.
     */
    @PatchMapping("/update/{id}")
    public ResponseEntity<Book> updateBookStock(
            @PathVariable Long id,
            @Valid @RequestBody BookUpdateStockDTO req) {

        Book updated = bookService.updateBook(id, req);
        return ResponseEntity.ok(updated);
    }

    /**
     * GET /api/books/{id}
     *
     * Nếu không tìm thấy, bookService.findBookById() sẽ tự ném ResourceNotFoundException
     * (đã viết ở bài 2) — GlobalExceptionHandler bắt exception này và trả về
     * HTTP 404 kèm JSON đẹp {status, message, timestamp} thay vì stack trace mặc định.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        Book book = bookService.findBookById(id);
        return ResponseEntity.ok(book);
    }
}
