package com.example.library.validation;

import com.example.library.repository.BookRepository;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * ✅ Class hiện thực ConstraintValidator<ExistingBookId, Long>.
 *
 * ĐIỂM QUAN TRỌNG: Spring Boot mặc định đã cấu hình sẵn LocalValidatorFactoryBean
 * sử dụng SpringConstraintValidatorFactory — nghĩa là MỌI ConstraintValidator
 * (kể cả class tự định nghĩa như thế này) đều được Spring khởi tạo như một Bean,
 * cho phép @Autowired hoạt động bình thường NGAY CẢ KHI class này không có
 * @Component. Đây chính là cách "chặn ngay từ lúc nhận Request" mà không cần
 * Service tự gọi Repository kiểm tra thủ công.
 */
public class BookIdValidator implements ConstraintValidator<ExistingBookId, Long> {

    @Autowired
    private BookRepository bookRepository;

    @Override
    public void initialize(ExistingBookId constraintAnnotation) {
        // Không cần khởi tạo gì thêm
    }

    @Override
    public boolean isValid(Long bookId, ConstraintValidatorContext context) {
        // Nếu bookId là null -> để @NotNull (khai báo riêng nếu cần) xử lý,
        // annotation này chỉ tập trung kiểm tra "CÓ TỒN TẠI hay không"
        if (bookId == null) {
            return true;
        }

        // Truy vấn thẳng Database để kiểm tra — đây là điểm khác biệt cốt lõi
        // so với các Custom Annotation validate offline (không cần DB) trước đó
        return bookRepository.existsById(bookId);
    }
}
