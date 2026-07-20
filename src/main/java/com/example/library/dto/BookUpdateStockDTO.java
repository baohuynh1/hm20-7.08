package com.example.library.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

/**
 * DTO dùng làm @RequestBody cho API PATCH /api/books/update/{id}.
 * Chỉ chứa DUY NHẤT field cần sửa (stock), đúng tinh thần PATCH —
 * cập nhật một phần, không đụng đến các field khác của Book.
 */
public class BookUpdateStockDTO {

    @NotNull(message = "Số lượng tồn không được để trống")
    @Min(value = 0, message = "Số lượng tồn không được là số âm")
    private Integer stock;

    public BookUpdateStockDTO() {
    }

    public BookUpdateStockDTO(Integer stock) {
        this.stock = stock;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }
}
