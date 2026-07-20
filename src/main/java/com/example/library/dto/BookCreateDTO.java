package com.example.library.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.web.multipart.MultipartFile;

/**
 * DTO dùng làm tham số cho API POST /api/books (Content-Type: multipart/form-data),
 * hứng qua @ModelAttribute vì cần nhận cả text (title, author, stock) LẪN file (coverImage).
 */
public class BookCreateDTO {

    @NotBlank(message = "Tên sách không được để trống")
    private String title;

    private String author;

    @NotNull(message = "Số lượng tồn không được để trống")
    @Min(value = 0, message = "Số lượng tồn không được là số âm")
    private Integer stock;

    // Không bắt buộc @NotNull ở đây — coi ảnh bìa là tùy chọn, tùy nghiệp vụ có thể đổi lại
    private MultipartFile coverImage;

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

    public MultipartFile getCoverImage() {
        return coverImage;
    }

    public void setCoverImage(MultipartFile coverImage) {
        this.coverImage = coverImage;
    }
}
