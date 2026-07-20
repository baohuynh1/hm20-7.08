package com.example.library.model;

import jakarta.persistence.*;

/**
 * Entity ánh xạ tới bảng "books" trong PostgreSQL.
 */
@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String author;

    @Column(nullable = false)
    private Integer stock;

    // Lưu tên/đường dẫn file ảnh bìa (KHÔNG lưu binary ảnh trực tiếp vào DB)
    @Column(name = "cover_url")
    private String coverUrl;

    public Book() {
        // Constructor rỗng bắt buộc cho JPA
    }

    public Book(String title, String author, Integer stock, String coverUrl) {
        this.title = title;
        this.author = author;
        this.stock = stock;
        this.coverUrl = coverUrl;
    }

    // ===== Getter & Setter =====

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public String getCoverUrl() {
        return coverUrl;
    }

    public void setCoverUrl(String coverUrl) {
        this.coverUrl = coverUrl;
    }
}
