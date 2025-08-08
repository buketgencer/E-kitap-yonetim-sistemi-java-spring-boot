package com.example.ekitap.controller;

import com.example.ekitap.dto.BookDto;
import com.example.ekitap.entity.Book;
import com.example.ekitap.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/books")
@CrossOrigin(origins = "*")
public class BookController {

    private final BookService bookService;

    @Autowired
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // Tüm kitapları listele
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllBooks() {
        try {
            List<BookDto> books = bookService.getAllBooks();
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Kitaplar başarıyla getirildi");
            response.put("data", books);
            response.put("total", books.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return createErrorResponse("Kitaplar getirilirken hata oluştu: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // ID ile kitap getir
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getBookById(@PathVariable Long id) {
        try {
            Optional<BookDto> book = bookService.getBookById(id);
            if (book.isPresent()) {
                Map<String, Object> response = new HashMap<>();
                response.put("success", true);
                response.put("message", "Kitap başarıyla bulundu");
                response.put("data", book.get());
                return ResponseEntity.ok(response);
            } else {
                return createErrorResponse("Kitap bulunamadı", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return createErrorResponse("Kitap getirilirken hata oluştu: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Yeni kitap ekle
    @PostMapping
    public ResponseEntity<Map<String, Object>> createBook(@Valid @RequestBody BookDto bookDto) {
        try {
            BookDto createdBook = bookService.createBook(bookDto);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Kitap başarıyla eklendi");
            response.put("data", createdBook);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (RuntimeException e) {
            return createErrorResponse(e.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            return createErrorResponse("Kitap eklenirken hata oluştu: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Kitap güncelle
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateBook(@PathVariable Long id, @Valid @RequestBody BookDto bookDto) {
        try {
            BookDto updatedBook = bookService.updateBook(id, bookDto);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Kitap başarıyla güncellendi");
            response.put("data", updatedBook);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return createErrorResponse(e.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            return createErrorResponse("Kitap güncellenirken hata oluştu: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Kitap sil
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteBook(@PathVariable Long id) {
        try {
            bookService.deleteBook(id);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Kitap başarıyla silindi");
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return createErrorResponse(e.getMessage(), HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return createErrorResponse("Kitap silinirken hata oluştu: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Kitap ara (genel arama)
    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> searchBooks(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Book.StockStatus stockStatus) {
        try {
            List<BookDto> books;

            if (keyword != null && !keyword.trim().isEmpty()) {
                books = bookService.searchBooksByKeyword(keyword);
            } else if (title != null && !title.trim().isEmpty()) {
                books = bookService.searchBooksByTitle(title);
            } else if (author != null && !author.trim().isEmpty()) {
                books = bookService.searchBooksByAuthor(author);
            } else if (category != null && !category.trim().isEmpty()) {
                books = bookService.getBooksByCategory(category);
            } else if (stockStatus != null) {
                books = bookService.getBooksByStockStatus(stockStatus);
            } else {
                books = bookService.getAllBooks();
            }

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Arama tamamlandı");
            response.put("data", books);
            response.put("total", books.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return createErrorResponse("Arama yapılırken hata oluştu: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Kategoriye göre kitapları listele
    @GetMapping("/category/{category}")
    public ResponseEntity<Map<String, Object>> getBooksByCategory(@PathVariable String category) {
        try {
            List<BookDto> books = bookService.getBooksByCategory(category);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Kategoriye göre kitaplar getirildi");
            response.put("data", books);
            response.put("total", books.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return createErrorResponse("Kitaplar getirilirken hata oluştu: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Fiyat aralığına göre kitapları listele
    @GetMapping("/price-range")
    public ResponseEntity<Map<String, Object>> getBooksByPriceRange(
            @RequestParam BigDecimal minPrice,
            @RequestParam BigDecimal maxPrice) {
        try {
            List<BookDto> books = bookService.getBooksByPriceRange(minPrice, maxPrice);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Fiyat aralığına göre kitaplar getirildi");
            response.put("data", books);
            response.put("total", books.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return createErrorResponse("Kitaplar getirilirken hata oluştu: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Gelişmiş arama
    @GetMapping("/advanced-search")
    public ResponseEntity<Map<String, Object>> advancedSearch(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Book.StockStatus stockStatus,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(required = false) Integer minPageCount) {
        try {
            List<BookDto> books = bookService.advancedSearch(title, author, category, stockStatus, minPrice, maxPrice, minPageCount);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Gelişmiş arama tamamlandı");
            response.put("data", books);
            response.put("total", books.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return createErrorResponse("Gelişmiş arama yapılırken hata oluştu: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Tüm kategorileri getir
    @GetMapping("/categories")
    public ResponseEntity<Map<String, Object>> getAllCategories() {
        try {
            List<String> categories = bookService.getAllCategories();
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Kategoriler başarıyla getirildi");
            response.put("data", categories);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return createErrorResponse("Kategoriler getirilirken hata oluştu: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Tüm yazarları getir
    @GetMapping("/authors")
    public ResponseEntity<Map<String, Object>> getAllAuthors() {
        try {
            List<String> authors = bookService.getAllAuthors();
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Yazarlar başarıyla getirildi");
            response.put("data", authors);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return createErrorResponse("Yazarlar getirilirken hata oluştu: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // İstatistikler
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStats() {
        try {
            Map<String, Object> stats = new HashMap<>();
            stats.put("totalBooks", bookService.getTotalBookCount());
            stats.put("availableBooks", bookService.getBookCountByStockStatus(Book.StockStatus.AVAILABLE));
            stats.put("outOfStockBooks", bookService.getBookCountByStockStatus(Book.StockStatus.OUT_OF_STOCK));
            stats.put("totalCategories", bookService.getAllCategories().size());
            stats.put("totalAuthors", bookService.getAllAuthors().size());

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "İstatistikler başarıyla getirildi");
            response.put("data", stats);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return createErrorResponse("İstatistikler getirilirken hata oluştu: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Hata response'u oluşturma helper metodu
    private ResponseEntity<Map<String, Object>> createErrorResponse(String message, HttpStatus status) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", false);
        response.put("message", message);
        response.put("data", null);
        return ResponseEntity.status(status).body(response);
    }
}