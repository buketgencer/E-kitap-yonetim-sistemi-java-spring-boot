package com.example.ekitap.repository;

import com.example.ekitap.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    // Kitap adına göre arama (büyük/küçük harf duyarsız)
    List<Book> findByTitleContainingIgnoreCase(String title);

    // Yazar adına göre kitapları bulma
    List<Book> findByAuthorContainingIgnoreCase(String author);

    // Kategoriye göre kitapları bulma
    List<Book> findByCategory(String category);

    // Stok durumuna göre kitapları bulma
    List<Book> findByStockStatus(Book.StockStatus stockStatus);

    // ISBN ile kitap bulma
    Optional<Book> findByIsbn(String isbn);

    // Fiyat aralığına göre kitapları bulma
    List<Book> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);

    // Fiyata göre kitapları bulma (büyük eşit)
    List<Book> findByPriceGreaterThanEqual(BigDecimal price);

    // Fiyata göre kitapları bulma (küçük eşit)
    List<Book> findByPriceLessThanEqual(BigDecimal price);

    // Sayfa sayısına göre kitapları bulma
    List<Book> findByPageCountGreaterThan(Integer pageCount);

    // Kategori ve stok durumuna göre kitapları bulma
    List<Book> findByCategoryAndStockStatus(String category, Book.StockStatus stockStatus);

    // Özel sorgu: Yazar ve kategori kombinasyonu
    @Query("SELECT b FROM Book b WHERE b.author LIKE %:author% AND b.category = :category")
    List<Book> findByAuthorAndCategory(@Param("author") String author, @Param("category") String category);

    // Özel sorgu: Başlık, yazar veya kategori ile arama
    @Query("SELECT b FROM Book b WHERE " +
            "LOWER(b.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(b.author) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(b.category) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Book> searchByKeyword(@Param("keyword") String keyword);

    // Tüm kategorileri getirme
    @Query("SELECT DISTINCT b.category FROM Book b ORDER BY b.category")
    List<String> findAllCategories();

    // Tüm yazarları getirme
    @Query("SELECT DISTINCT b.author FROM Book b ORDER BY b.author")
    List<String> findAllAuthors();

    // Toplam kitap sayısı
    @Query("SELECT COUNT(b) FROM Book b")
    long countAllBooks();

    // Kategoriye göre kitap sayısı
    @Query("SELECT COUNT(b) FROM Book b WHERE b.category = :category")
    long countBooksByCategory(@Param("category") String category);

    // Stok durumuna göre kitap sayısı
    @Query("SELECT COUNT(b) FROM Book b WHERE b.stockStatus = :stockStatus")
    long countBooksByStockStatus(@Param("stockStatus") Book.StockStatus stockStatus);
}