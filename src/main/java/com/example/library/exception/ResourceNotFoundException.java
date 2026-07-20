package com.example.library.exception;

/**
 * Ném ra khi Client truy cập/thao tác trên một Book với ID không tồn tại
 * trong Database.
 *
 * Lưu ý: Ở bài này, exception chỉ ĐƯỢC NÉM RA khi không tìm thấy sách.
 * Việc xây dựng GlobalExceptionHandler để chuyển exception này thành đúng
 * HTTP 404 (thay vì để lộ mã lỗi 500 mặc định) sẽ được thực hiện ở bài tập
 * tiếp theo, đúng như đề bài đã ghi chú "(sẽ được xử lý ở bài 3)".
 */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
