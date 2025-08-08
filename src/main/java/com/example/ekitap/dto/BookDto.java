package com.example.ekitap.dto;

import com.example.ekitap.entity.Book;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class BookDto {

    private Long id;

    @NotBlank(message = "Kitap adı zorunludur")
    @Size(min = 3, max = 100, message = "Kitap adı 3-100 karakter arasında olmalıdır")
    private String title;

    @NotBlank(message = "Yazar adı zorunludur")
    private String author;

    @NotBlank(message = "ISBN zorunludur")
    @Size(min = 13, max = 13, message = "ISBN 13 karakter olmalıdır")
    private String isbn;

    private LocalDate publicationDate;

    @Min(value = 1, message = "Sayfa sayısı en az 1 olmalıdır")
    private Integer pageCount;

    @NotBlank(message = "Kategori zorunludur")
    private String category;

    @DecimalMin(value = "0.0", message = "Fiyat 0'dan küçük olamaz")
    private BigDecimal price;

    private Book.StockStatus stockStatus;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Constructors
    public BookDto() {}

    public BookDto(String title, String author, String isbn, LocalDate publicationDate,
                   Integer pageCount, String category, BigDecimal price, Book.StockStatus stockStatus) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationDate = publicationDate;
        this.pageCount = pageCount;
        this.category = category;
        this.price = price;
        this.stockStatus = stockStatus;
    }

    // Entity'den DTO'ya dönüştürme
    public static BookDto fromEntity(Book book) {
        BookDto dto = new BookDto();
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setAuthor(book.getAuthor());
        dto.setIsbn(book.getIsbn());
        dto.setPublicationDate(book.getPublicationDate());
        dto.setPageCount(book.getPageCount());
        dto.setCategory(book.getCategory());
        dto.setPrice(book.getPrice());
        dto.setStockStatus(book.getStockStatus());
        dto.setCreatedAt(book.getCreatedAt());
        dto.setUpdatedAt(book.getUpdatedAt());
        return dto;
    }

    // DTO'dan Entity'ye dönüştürme
    public Book toEntity() {
        Book book = new Book();
        book.setId(this.id);
        book.setTitle(this.title);
        book.setAuthor(this.author);
        book.setIsbn(this.isbn);
        book.setPublicationDate(this.publicationDate);
        book.setPageCount(this.pageCount);
        book.setCategory(this.category);
        book.setPrice(this.price);
        book.setStockStatus(this.stockStatus != null ? this.stockStatus : Book.StockStatus.AVAILABLE);
        return book;
    }

    // Getters and Setters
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

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public LocalDate getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(LocalDate publicationDate) {
        this.publicationDate = publicationDate;
    }

    public Integer getPageCount() {
        return pageCount;
    }

    public void setPageCount(Integer pageCount) {
        this.pageCount = pageCount;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Book.StockStatus getStockStatus() {
        return stockStatus;
    }

    public void setStockStatus(Book.StockStatus stockStatus) {
        this.stockStatus = stockStatus;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public String toString() {
        return "BookDto{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", isbn='" + isbn + '\'' +
                ", publicationDate=" + publicationDate +
                ", pageCount=" + pageCount +
                ", category='" + category + '\'' +
                ", price=" + price +
                ", stockStatus=" + stockStatus +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}