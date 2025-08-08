package com.example.ekitap;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EKitapYonetimApplication {

    public static void main(String[] args) {
        SpringApplication.run(EKitapYonetimApplication.class, args);

        System.out.println("=".repeat(60));
        System.out.println("🚀 E-Kitap Yönetim Sistemi Başlatıldı!");
        System.out.println("📱 Uygulama URL: http://localhost:8089");
        System.out.println("🗄️  H2 Console: http://localhost:8089/h2-console");
        System.out.println("📚 API Endpoints:");
        System.out.println("   GET    /api/books         - Tüm kitapları listele");
        System.out.println("   GET    /api/books/{id}    - ID ile kitap getir");
        System.out.println("   POST   /api/books         - Yeni kitap ekle");
        System.out.println("   PUT    /api/books/{id}    - Kitap güncelle");
        System.out.println("   DELETE /api/books/{id}    - Kitap sil");
        System.out.println("   GET    /api/books/search  - Kitap ara");
        System.out.println("=".repeat(60));
    }
}