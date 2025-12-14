# 🌾 Ürün Borsası & Tahıl Satış Sistemi

Bu proje, tarım ürünlerinin (tahıl, bakliyat vb.) piyasa verilerini takip etmek, ürün detaylarını incelemek ve sektörel blog yazılarını paylaşmak amacıyla geliştirilmiş modern bir web uygulamasıdır.

## 🚀 Özellikler

*   **Ürün Borsası:** Anlık tahıl fiyatlarını ve günlük endeks değişimlerini (pozitif/negatif) görsel olarak takip edebilme.
*   **Ürün Detayları:** Her ürün için detaylı açıklama, görsel ve fiyat bilgilerini içeren özel sayfalar.
*   **Blog Sistemi:**
    *   Kullanıcıların sektörel haberleri ve analizleri okuyabileceği blog bölümü.
    *   Kayıtlı kullanıcıların kendi blog yazılarını (resim, başlık, içerik) ekleyebilmesi, düzenleyebilmesi ve silebilmesi.
    *   Resim yükleme desteği.
*   **Üyelik Sistemi:**
    *   Kullanıcı kayıt ve giriş işlemleri.
    *   Güvenli şifreleme (BCrypt).
    *   Yetkilendirme (Blog yazısı ekleme sadece üyelere özeldir).
*   **Kurumsal Sayfalar:** Hakkımızda ve İletişim sayfaları (Google Maps entegrasyonu ile).
*   **Responsive Tasarım:** Mobil ve masaüstü uyumlu modern arayüz (Bootstrap 5).

## 🛠️ Kullanılan Teknolojiler

*   **Backend:** Java 17, Spring Boot 3.x
*   **Veritabanı:** MySQL (JPA / Hibernate)
*   **Frontend:** Thymeleaf, HTML5, CSS3, Bootstrap 5
*   **Güvenlik:** Spring Security
*   **Araçlar:** Maven, Lombok

## ⚙️ Kurulum ve Çalıştırma

1.  **Veritabanı Ayarları:**
    *   MySQL veritabanınızda `tahil` adında bir veritabanı oluşturun (veya `application.properties` dosyasındaki `createDatabaseIfNotExist=true` ayarı sayesinde otomatik oluşmasını bekleyin).
    *   `src/main/resources/application.properties` dosyasındaki veritabanı kullanıcı adı ve şifresini kendi sisteminize göre düzenleyin:
        ```properties
        spring.datasource.username=root
        spring.datasource.password=sifreniz
        ```

2.  **Projeyi Derleme:**
    Proje dizininde terminali açın ve aşağıdaki komutu çalıştırın:
    ```bash
    ./mvnw clean install
    ```

3.  **Uygulamayı Başlatma:**
    ```bash
    ./mvnw spring-boot:run
    ```

4.  **Erişim:**
    Tarayıcınızda `http://localhost:9090` adresine gidin.

## 📂 Proje Yapısı

*   `src/main/java/edu/microservice/tahilSystem`:
    *   `config`: Uygulama ve güvenlik yapılandırmaları.
    *   `controller`: Web isteklerini karşılayan sınıflar.
    *   `model`: Veritabanı tablolarını temsil eden sınıflar (Entity).
    *   `repository`: Veritabanı erişim katmanı.
    *   `service`: İş mantığı katmanı.
    *   `dto` & `mapper`: Veri transfer objeleri ve dönüşüm sınıfları.
*   `src/main/resources/templates`: Thymeleaf HTML şablonları.
*   `src/main/resources/static`: CSS, JS ve resim dosyaları.
*   `uploads`: Kullanıcılar tarafından yüklenen blog resimleri bu klasörde saklanır.

## 📝 Notlar

*   Uygulama ilk kez çalıştırıldığında `AppConfig` sınıfı sayesinde veritabanına örnek veriler (tahıllar ve blog yazıları) otomatik olarak yüklenir.
*   Geliştirme ortamında resim yükleme sorunlarını aşmak için yüklenen dosyalar proje kök dizinindeki `uploads` klasörüne kaydedilir ve buradan sunulur.

## 🤝 Katkıda Bulunma

1.  Bu projeyi fork'layın.
2.  Yeni bir özellik dalı (feature branch) oluşturun (`git checkout -b yeni-ozellik`).
3.  Değişikliklerinizi commit edin (`git commit -m 'Yeni özellik eklendi'`).
4.  Dalınızı push edin (`git push origin yeni-ozellik`).
5.  Bir Pull Request oluşturun.

---
© 2025 Ürün Borsası A.Ş. Tüm hakları saklıdır.
