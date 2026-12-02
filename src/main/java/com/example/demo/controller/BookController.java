package com.example.demo.controller;

import com.example.demo.model.Book;
import com.example.demo.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Collections;

@Controller
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping
    public String listBooks(
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "asc") String sortDir,
            Model model) {

        try {
            Page<Book> bookPage = bookService.searchAndPaginateBooks(keyword, page, size, sortDir);

            if (page >= bookPage.getTotalPages() && bookPage.getTotalPages() > 0) {
                model.addAttribute("errorMessage", "Trang yêu cầu (" + (page + 1) + ") vượt quá tổng số trang hiện có (" + bookPage.getTotalPages() + ").");
            }

            model.addAttribute("bookPage", bookPage);
            model.addAttribute("books", bookPage.getContent());
            model.addAttribute("currentPage", page);
            model.addAttribute("totalPages", bookPage.getTotalPages());
            model.addAttribute("totalItems", bookPage.getTotalElements());
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", "Lỗi tham số phân trang: " + e.getMessage());
            model.addAttribute("books", Collections.emptyList());
            model.addAttribute("currentPage", 0);
            model.addAttribute("totalPages", 0);
            model.addAttribute("totalItems", 0);
        }

        model.addAttribute("keyword", keyword);
        model.addAttribute("size", size);
        model.addAttribute("sortDir", sortDir);

        return "books";
    }
}