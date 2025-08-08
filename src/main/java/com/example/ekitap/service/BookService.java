package com.example.ekitap.service;

import com.example.ekitap.dto.BookDto;
import com.example.ekitap.entity.Book;
import com.example.ekitap.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class BookService {

    private final BookRepository bookRepository;

    @Autowired
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // Tüm kitapları getir
    @Transactional(readOnly = true)
    public List<BookDto> getAllBooks() {
        return bookRepository.findAll()
                .stream()
                .map(BookDto::fromEntity)
                .collect(Collectors.toList());
    }

    // ID ile kitap getir
    @Transactional(readOnly = true)
    public Optional<BookDto> getBookById(Long id) {
        return bookRepository.findById(id)
                .map(BookDto::fromEntity);
    }

    // ISBN ile kitap getir
    @Transactional(readOnly = true)
    public Optional<BookDto> getBookByIsbn(String isbn) {
        return bookRepository.findByIsbn(isbn)
                .map(BookDto::fromEntity);
    }

    // Yeni kitap ekle
    public BookDto createBook(BookDto bookDto) {
        // ISBN'in benzersiz olup olmadığını kontrol et
        if (bookRepository.findByIsbn(bookDto.getIsbn()).isPresent()) {
            throw new RuntimeException("Bu ISBN ile zaten bir kitap mevcut: " + bookDto.getIsbn());
        }

        Book book = bookDto.toEntity();
        Book savedBook = bookRepository.save(book);
        return BookDto.fromEntity(savedBook);
    }

    // Kitap güncelle
    public BookDto updateBook(Long id, BookDto bookDto) {
        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Kitap bulunamadı: " + id));

        // ISBN değiştiriliyorsa benzersizlik kontrolü yap
        if (!existingBook.getIsbn().equals(bookDto.getIsbn())) {
            Optional<Book> bookWithSameIsbn = bookRepository.findByIsbn(bookDto.getIsbn());
            if (bookWithSameIsbn.isPresent() && !bookWithSameIsbn.get().getId().equals(id)) {
                throw new RuntimeException("Bu ISBN ile başka bir kitap mevcut: " + bookDto.getIsbn());
            }
        }

        // Mevcut kitabı güncelle
        existingBook.setTitle(bookDto.getTitle());
        existingBook.setAuthor(bookDto.getAuthor());
        existingBook.setIsbn(bookDto.getIsbn());
        existingBook.setPublicationDate(bookDto.getPublicationDate());
        existingBook.setPageCount(bookDto.getPageCount());
        existingBook.setCategory(bookDto.getCategory());
        existingBook.setPrice(bookDto.getPrice());
        existingBook.setStockStatus(bookDto.getStockStatus());

        Book updatedBook = bookRepository.save(existingBook);
        return BookDto.fromEntity(updatedBook);
    }

    // Kitap sil
    public void deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new RuntimeException("Kitap bulunamadı: " + id);
        }
        bookRepository.deleteById(id);
    }

    // Kitap adına göre arama
    @Transactional(readOnly = true)
    public List<BookDto> searchBooksByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title)
                .stream()
                .map(BookDto::fromEntity)
                .collect(Collectors.toList());
    }

    // Yazar adına göre arama
    @Transactional(readOnly = true)
    public List<BookDto> searchBooksByAuthor(String author) {
        return bookRepository.findByAuthorContainingIgnoreCase(author)
                .stream()
                .map(BookDto::fromEntity)
                .collect(Collectors.toList());
    }

    // Kategoriye göre kitapları getir
    @Transactional(readOnly = true)
    public List<BookDto> getBooksByCategory(String category) {
        return bookRepository.findByCategory(category)
                .stream()
                .map(BookDto::fromEntity)
                .collect(Collectors.toList());
    }

    // Stok durumuna göre kitapları getir
    @Transactional(readOnly = true)
    public List<BookDto> getBooksByStockStatus(Book.StockStatus stockStatus) {
        return bookRepository.findByStockStatus(stockStatus)
                .stream()
                .map(BookDto::fromEntity)
                .collect(Collectors.toList());
    }

    // Fiyat aralığına göre kitapları getir
    @Transactional(readOnly = true)
    public List<BookDto> getBooksByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        return bookRepository.findByPriceBetween(minPrice, maxPrice)
                .stream()
                .map(BookDto::fromEntity)
                .collect(Collectors.toList());
    }

    // Anahtar kelimeye göre arama (başlık, yazar veya kategori)
    @Transactional(readOnly = true)
    public List<BookDto> searchBooksByKeyword(String keyword) {
        return bookRepository.searchByKeyword(keyword)
                .stream()
                .map(BookDto::fromEntity)
                .collect(Collectors.toList());
    }

    // Tüm kategorileri getir
    @Transactional(readOnly = true)
    public List<String> getAllCategories() {
        return bookRepository.findAllCategories();
    }

    // Tüm yazarları getir
    @Transactional(readOnly = true)
    public List<String> getAllAuthors() {
        return bookRepository.findAllAuthors();
    }

    // İstatistikler
    @Transactional(readOnly = true)
    public long getTotalBookCount() {
        return bookRepository.countAllBooks();
    }

    @Transactional(readOnly = true)
    public long getBookCountByCategory(String category) {
        return bookRepository.countBooksByCategory(category);
    }

    @Transactional(readOnly = true)
    public long getBookCountByStockStatus(Book.StockStatus stockStatus) {
        return bookRepository.countBooksByStockStatus(stockStatus);
    }

    // Gelişmiş arama
    @Transactional(readOnly = true)
    public List<BookDto> advancedSearch(String title, String author, String category,
                                        Book.StockStatus stockStatus, BigDecimal minPrice,
                                        BigDecimal maxPrice, Integer minPageCount) {
        List<Book> books = bookRepository.findAll();

        return books.stream()
                .filter(book -> title == null || book.getTitle().toLowerCase().contains(title.toLowerCase()))
                .filter(book -> author == null || book.getAuthor().toLowerCase().contains(author.toLowerCase()))
                .filter(book -> category == null || book.getCategory().equals(category))
                .filter(book -> stockStatus == null || book.getStockStatus().equals(stockStatus))
                .filter(book -> minPrice == null || book.getPrice().compareTo(minPrice) >= 0)
                .filter(book -> maxPrice == null || book.getPrice().compareTo(maxPrice) <= 0)
                .filter(book -> minPageCount == null || book.getPageCount() >= minPageCount)
                .map(BookDto::fromEntity)
                .collect(Collectors.toList());
    }
}