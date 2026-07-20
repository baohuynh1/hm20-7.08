package com.example.library.controller;

import com.example.library.dto.BorrowCreateDTO;
import com.example.library.model.Borrow;
import com.example.library.service.BorrowService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/borrows")
public class BorrowController {

    private final BorrowService borrowService;

    @Autowired
    public BorrowController(BorrowService borrowService) {
        this.borrowService = borrowService;
    }

    /**
     * POST /api/borrows
     *
     * @Valid kích hoạt @NotBlank (username) VÀ @ExistingBookId (bookId).
     * Nếu bookId không tồn tại trong DB, Spring ném MethodArgumentNotValidException
     * NGAY TẠI ĐÂY — method body bên dưới KHÔNG BAO GIỜ được thực thi,
     * đúng yêu cầu "Code trong Controller không hề chạy".
     *
     * Lỗi được GlobalExceptionHandler (đã xây dựng ở bài trước) bắt và trả về
     * HTTP 400 kèm message "Sách không tồn tại trong hệ thống".
     */
    @PostMapping
    public ResponseEntity<Borrow> createBorrow(@Valid @RequestBody BorrowCreateDTO req) {
        Borrow created = borrowService.createBorrow(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
}
