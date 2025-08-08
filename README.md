* API Test Etme 
1. Tüm Kitapları Listele
   GET http://localhost:8089/api/books
2. ID ile Kitap Getir
   GET http://localhost:8089/api/books/1
3. Yeni Kitap Ekle
   POST http://localhost:8089/api/books
   Content-Type: application/json

{
"title": "Test Kitabı",
"author": "Test Yazarı",
"isbn": "1234567890123",
"publicationDate": "2023-01-01",
"pageCount": 300,
"category": "Roman",
"price": 45.50,
"stockStatus": "AVAILABLE"
}
4. Kitap Ara
   GET http://localhost:8089/api/books/search?keyword=Suç
   🗄️ H2 Veritabanı Konsolu

Tarayıcıda http://localhost:8089/h2-console açın
Bağlantı ayarları:

JDBC URL: jdbc:h2:mem:testdb
User Name: sa
Password: password


"Connect" tıklayın
SQL sorguları çalıştırabilirsiniz:
sqlSELECT * FROM books;


🛠️ Postman ile Test

Postman'ı indirin ve kurun
Yeni bir Collection oluşturun
Yukarıdaki API endpoint'lerini test edin

**********************************
📋 Test Listesi:

✅ Tüm kitapları getir
✅ ID ile kitap getir
✅ Yeni kitap ekle
✅ Kitap güncelle
✅ Kitap sil
✅ Anahtar kelime arama
✅ Başlık arama
✅ Yazar arama
✅ Kategori arama
✅ Stok durumu arama
✅ Kategoriye göre listeleme
✅ Fiyat aralığı arama
✅ Gelişmiş arama (çoklu filtre)
✅ Tüm kategoriler
✅ Tüm yazarlar
✅ İstatistikler

**********************************

E-Kitap Yönetim Sistemi - API Test Örnekleri
🔍 1. Tüm Kitapları Getir
GET /api/books
CURL:
bashcurl -X GET http://localhost:8089/api/books
Postman:

Method: GET
URL: http://localhost:8089/api/books

Beklenen Response:
json{
"success": true,
"message": "Kitaplar başarıyla getirildi",
"data": [
{
"id": 1,
"title": "Suç ve Ceza",
"author": "Fyodor Dostoyevski",
"isbn": "9786052194141",
"publicationDate": "1866-01-01",
"pageCount": 671,
"category": "Roman",
"price": 45.50,
"stockStatus": "AVAILABLE"
}
],
"total": 20
}

🔍 2. ID ile Kitap Getir
GET /api/books/{id}
CURL:
bashcurl -X GET http://localhost:8089/api/books/1
Postman:

Method: GET
URL: http://localhost:8089/api/books/1

Beklenen Response:
json{
"success": true,
"message": "Kitap başarıyla bulundu",
"data": {
"id": 1,
"title": "Suç ve Ceza",
"author": "Fyodor Dostoyevski",
"isbn": "9786052194141",
"publicationDate": "1866-01-01",
"pageCount": 671,
"category": "Roman",
"price": 45.50,
"stockStatus": "AVAILABLE"
}
}

➕ 3. Yeni Kitap Ekle
POST /api/books
CURL:
bashcurl -X POST http://localhost:8089/api/books \
-H "Content-Type: application/json" \
-d '{
"title": "Yeni Test Kitabı",
"author": "Test Yazarı",
"isbn": "1234567890123",
"publicationDate": "2024-01-15",
"pageCount": 350,
"category": "Roman",
"price": 49.90,
"stockStatus": "AVAILABLE"
}'
Postman:

Method: POST
URL: http://localhost:8089/api/books
Headers: Content-Type: application/json
Body (raw JSON):

json{
"title": "Yeni Test Kitabı",
"author": "Test Yazarı",
"isbn": "1234567890123",
"publicationDate": "2024-01-15",
"pageCount": 350,
"category": "Roman",
"price": 49.90,
"stockStatus": "AVAILABLE"
}
Beklenen Response:
json{
"success": true,
"message": "Kitap başarıyla eklendi",
"data": {
"id": 21,
"title": "Yeni Test Kitabı",
"author": "Test Yazarı",
"isbn": "1234567890123",
"publicationDate": "2024-01-15",
"pageCount": 350,
"category": "Roman",
"price": 49.90,
"stockStatus": "AVAILABLE"
}
}

✏️ 4. Kitap Güncelle
PUT /api/books/{id}
CURL:
bashcurl -X PUT http://localhost:8089/api/books/1 \
-H "Content-Type: application/json" \
-d '{
"title": "Güncellenmiş Suç ve Ceza",
"author": "Fyodor Dostoyevski",
"isbn": "9786052194141",
"publicationDate": "1866-01-01",
"pageCount": 680,
"category": "Klasik Roman",
"price": 55.00,
"stockStatus": "AVAILABLE"
}'
Postman:

Method: PUT
URL: http://localhost:8089/api/books/1
Headers: Content-Type: application/json
Body (raw JSON):

json{
"title": "Güncellenmiş Suç ve Ceza",
"author": "Fyodor Dostoyevski",
"isbn": "9786052194141",
"publicationDate": "1866-01-01",
"pageCount": 680,
"category": "Klasik Roman",
"price": 55.00,
"stockStatus": "AVAILABLE"
}

🗑️ 5. Kitap Sil
DELETE /api/books/{id}
CURL:
bashcurl -X DELETE http://localhost:8089/api/books/1
Postman:

Method: DELETE
URL: http://localhost:8089/api/books/1

Beklenen Response:
json{
"success": true,
"message": "Kitap başarıyla silindi"
}

🔍 6. Anahtar Kelime ile Arama
GET /api/books/search?keyword={keyword}
CURL:
bashcurl -X GET "http://localhost:8089/api/books/search?keyword=Dostoyevski"
Postman:

Method: GET
URL: http://localhost:8089/api/books/search?keyword=Dostoyevski


🔍 7. Başlık ile Arama
GET /api/books/search?title={title}
CURL:
bashcurl -X GET "http://localhost:8089/api/books/search?title=1984"
Postman:

Method: GET
URL: http://localhost:8089/api/books/search?title=1984


🔍 8. Yazar ile Arama
GET /api/books/search?author={author}
CURL:
bashcurl -X GET "http://localhost:8089/api/books/search?author=George%20Orwell"
Postman:

Method: GET
URL: http://localhost:8089/api/books/search?author=George Orwell


🔍 9. Kategori ile Arama
GET /api/books/search?category={category}
CURL:
bashcurl -X GET "http://localhost:8089/api/books/search?category=Roman"
Postman:

Method: GET
URL: http://localhost:8089/api/books/search?category=Roman


🔍 10. Stok Durumu ile Arama
GET /api/books/search?stockStatus={stockStatus}
CURL:
bashcurl -X GET "http://localhost:8089/api/books/search?stockStatus=AVAILABLE"
Postman:

Method: GET
URL: http://localhost:8089/api/books/search?stockStatus=AVAILABLE


📚 11. Kategoriye Göre Kitapları Listele
GET /api/books/category/{category}
CURL:
bashcurl -X GET http://localhost:8089/api/books/category/Bilim
Postman:

Method: GET
URL: http://localhost:8089/api/books/category/Bilim


💰 12. Fiyat Aralığına Göre Arama
GET /api/books/price-range?minPrice={min}&maxPrice={max}
CURL:
bashcurl -X GET "http://localhost:8089/api/books/price-range?minPrice=20&maxPrice=50"
Postman:

Method: GET
URL: http://localhost:8089/api/books/price-range?minPrice=20&maxPrice=50


🔍 13. Gelişmiş Arama
GET /api/books/advanced-search
CURL:
bashcurl -X GET "http://localhost:8089/api/books/advanced-search?category=Roman&minPrice=20&maxPrice=60&stockStatus=AVAILABLE&minPageCount=200"
Postman:

Method: GET
URL: http://localhost:8089/api/books/advanced-search?category=Roman&minPrice=20&maxPrice=60&stockStatus=AVAILABLE&minPageCount=200

Query Parameters:

title: Kitap başlığı (isteğe bağlı)
author: Yazar adı (isteğe bağlı)
category: Kategori (isteğe bağlı)
stockStatus: AVAILABLE veya OUT_OF_STOCK (isteğe bağlı)
minPrice: Minimum fiyat (isteğe bağlı)
maxPrice: Maximum fiyat (isteğe bağlı)
minPageCount: Minimum sayfa sayısı (isteğe bağlı)


📁 14. Tüm Kategorileri Getir
GET /api/books/categories
CURL:
bashcurl -X GET http://localhost:8089/api/books/categories
Postman:

Method: GET
URL: http://localhost:8089/api/books/categories

Beklenen Response:
json{
"success": true,
"message": "Kategoriler başarıyla getirildi",
"data": [
"Bilim",
"Roman",
"Tarih"
]
}

👤 15. Tüm Yazarları Getir
GET /api/books/authors
CURL:
bashcurl -X GET http://localhost:8089/api/books/authors
Postman:

Method: GET
URL: http://localhost:8089/api/books/authors

Beklenen Response:
json{
"success": true,
"message": "Yazarlar başarıyla getirildi",
"data": [
"Fyodor Dostoyevski",
"George Orwell",
"Yuval Noah Harari"
]
}

📊 16. İstatistikleri Getir
GET /api/books/stats
CURL:
bashcurl -X GET http://localhost:8089/api/books/stats
Postman:

Method: GET
URL: http://localhost:8089/api/books/stats

Beklenen Response:
json{
"success": true,
"message": "İstatistikler başarıyla getirildi",
"data": {
"totalBooks": 20,
"availableBooks": 16,
"outOfStockBooks": 4,
"totalCategories": 3,
"totalAuthors": 18
}
}

❌ Hata Durumları
Mevcut Olmayan Kitap:
bashcurl -X GET http://localhost:8089/api/books/999
Response:
json{
"success": false,
"message": "Kitap bulunamadı",
"data": null
}
Duplicate ISBN Hatası:
bashcurl -X POST http://localhost:8089/api/books \
-H "Content-Type: application/json" \
-d '{
"title": "Test",
"author": "Test",
"isbn": "9786052194141"
}'
Response:
json{
"success": false,
"message": "Bu ISBN ile zaten bir kitap mevcut: 9786052194141",
"data": null
}
Validation Hatası:
bashcurl -X POST http://localhost:8089/api/books \
-H "Content-Type: application/json" \
-d '{
"title": "AB",
"author": "",
"isbn": "123"
}'
Response:
json{
"success": false,
"message": "Validation hatası",
"data": null
}

🧪 Test Sırası Önerisi

İstatistikleri kontrol edin → Başlangıç durumu
Tüm kitapları listeleyin → Mevcut veri görün
ID=1 ile kitap getirin → Tekil kayıt test
Yeni kitap ekleyin → CREATE test
Eklediğiniz kitabı güncelleyin → UPDATE test
Arama testleri yapın → SEARCH test
Kategori/yazar listelerini alın → FILTER test
İstatistikleri tekrar kontrol edin → Değişiklik görün
Kitap silin → DELETE test
Son istatistikleri kontrol edin → Silme etkisi

Bu sırayla test ederseniz tüm CRUD işlemlerini ve filtreleme özelliklerini doğrulayabilirsiniz! 🚀