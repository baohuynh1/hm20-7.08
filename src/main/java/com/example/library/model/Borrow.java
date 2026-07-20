package com.example.library.model;

import jakarta.persistence.*;

/**
 * Entity ánh xạ tới bảng "borrows" — phiếu mượn sách.
 * Lưu ý: bookId ở đây là Long thô (không dùng @ManyToOne tới Book), đúng như
 * đề bài mô tả — việc kiểm tra bookId hợp lệ đã được đảm bảo TRƯỚC ĐÓ
 * bởi @ExistingBookId ngay tại tầng validate, nên Service không cần
 * (và đề bài không yêu cầu) thiết lập quan hệ Entity-to-Entity ở đây.
 */
@Entity
@Table(name = "borrows")
public class Borrow {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String username;

    @Column(name = "book_id", nullable = false)
    private Long bookId;

    public Borrow() {
        // Constructor rỗng bắt buộc cho JPA
    }

    public Borrow(String username, Long bookId) {
        this.username = username;
        this.bookId = bookId;
    }

    // ===== Getter & Setter =====

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Long getBookId() {
        return bookId;
    }

    public void setBookId(Long bookId) {
        this.bookId = bookId;
    }
}
