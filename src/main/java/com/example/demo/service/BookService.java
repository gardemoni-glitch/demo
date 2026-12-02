package com.example.demo.service;

import com.example.demo.model.Book;
import com.example.demo.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    private static final int MAX_PAGE_SIZE = 20;

    @Autowired
    private BookRepository bookRepository;

    public Page<Book> searchAndPaginateBooks(String keyword, int page, int size, String sortDir) {
        if (page < 0) {
            throw new IllegalArgumentException("Số trang không được nhỏ hơn 0!");
        }
        if (size <= 0 || size > MAX_PAGE_SIZE) {
            throw new IllegalArgumentException("Kích thước trang phải nằm trong khoảng từ 1 đến " + MAX_PAGE_SIZE + "!");
        }

        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by("price").descending()
                : Sort.by("price").ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        if (keyword != null && !keyword.trim().isEmpty()) {
            return bookRepository.findByTitleContainingIgnoreCase(keyword.trim(), pageable);
        }
        return bookRepository.findAll(pageable);
    }
}