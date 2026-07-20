package com.example.library.service;

import com.example.library.dto.BorrowCreateDTO;
import com.example.library.model.Borrow;
import com.example.library.repository.BorrowRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BorrowService {

    private final BorrowRepository borrowRepository;

    @Autowired
    public BorrowService(BorrowRepository borrowRepository) {
        this.borrowRepository = borrowRepository;
    }

    /**
     * ✅ createBorrow — LƯU Ý: phương thức này KHÔNG cần tự kiểm tra
     * bookId có tồn tại hay không nữa. Việc kiểm tra đó đã được chặn
     * TRƯỚC ĐÓ bởi @ExistingBookId ngay tại tầng validate (@Valid ở Controller) —
     * nếu code chạy tới được đây, nghĩa là bookId CHẮC CHẮN đã hợp lệ.
     */
    public Borrow createBorrow(BorrowCreateDTO req) {
        Borrow borrow = new Borrow(req.getUsername(), req.getBookId());
        return borrowRepository.save(borrow);
    }
}
