# 🏋️ FitCreaption - Premium Spor Salonu Yönetim & Makro Takip Sistemi

> **📝 ÖNEMLİ AKADEMİK NOT:** Bu proje, Malatya Turgut Özal Üniversitesi (MTÜ) Mühendislik ve Doğa Bilimleri Fakültesi **Yazılım Mühendisliği Bölümü** bünyesinde geliştirilmiş bir **Dönem Ödevi/Projesi** çalışmasıdır. Projenin tüm backend mimarisi, veritabanı entegrasyonları ve kullanıcı arayüzü özgün olarak tasarlanıp kodlanmıştır.

FitCreaption; modern spor salonu işletmelerinin rütbe hiyerarşilerini (Salon Sahibi, Kişisel Antrenör) ve üyelerin günlük gelişimlerini (Egzersiz, Makro Besin, Antropometrik Ölçü) takip edebileceği, **Spring Boot** ve **MongoDB (NoSQL)** tabanlı, kurumsal mimariye uygun bir web uygulamasıdır.

---

## 🛠️ Proje Geliştirme Günlüğü & Kazanımlar (Öğrenim Süreci)

Bu projenin geliştirilmesi aşama aşama kaydedilmiş olup, bir yazılım mühendisi adayı olarak elde edilen deneyimler ve çözülen problemler aşağıda kronolojik olarak listelenmiştir:

### 📅 GÜN 1: Kurumsal Mimari ve Spring Boot Temelleri
Projenin ilk gününde, büyük ölçekli kurumsal şirketlerin (ASELSAN vb.) sunduğu esneklik, sürdürülebilirlik ve yüksek performans nedeniyle neden **Java** dilini tercih ettiğini derinlemesine analiz ettim. Spring Boot ekosisteminin modern web altyapılarındaki gücünü keşfederek şu temel kavramları pratiğe döktüm:

* **Spring Boot Çekirdeği:** Projenin bağımsız bir şekilde ayağa kalkmasını sağlayan, HTTP altyapısını yöneten ve tüm alt bileşenlerin birbiriyle haberleşmesini sağlayan ana iskeleti kurdum.
* **Dependency & Paket Yönetimi (Maven & Pom.xml):** `pom.xml` dosyasının projenin bir "malzeme listesi" olduğunu; Maven'ın bu dosyayı okuyarak internet üzerindeki merkezi depolardan (Central Repository) gerekli kod paketlerini otomatik olarak çektiğini öğrendim. `mvnw` (Maven Wrapper) komutunu çalıştırarak bu malzeme listesini güvenli bir şekilde onaylamayı deneyimledim.
* **Katmanlı Mimari Tasarımı (Layered Architecture):** Temiz ve yönetilebilir kod yazmak amacıyla projeyi katmanlara ayırdım:
  * **Model (`Exercise.java`):** Antrenman verilerinin (hareket adı, set, tekrar) veri yapısını ve kapsülleme (encapsulation) kurallarını belirleyen katman.
  * **Controller (`ExerciseController.java`):** `/api/exercises` endpoint'i üzerinden uygulamanın dış dünyaya bakan yüzünü oluşturdum. Tarayıcıdan veya mobilden gelen HTTP isteklerini (Request) karşılayıp doğru cevabı (Response) dönen mekanizmayı kavradım.
  * **Repository:** Veritabanına doğrudan sorgu atarak "bana tüm egzersizleri getir" komutunu yürüten veri erişim katmanını yapılandırdım.

### 📅 GÜN 2: Kullanıcı Deneyimi, Hata Ayıklama ve İş Mantığı (Business Logic)
Projenin ikinci gününde frontend ile backend'i entegre etmeye odaklanarak gerçek hayat senaryolarını simüle ettim:

* **Modern Kayıt Sistemi:** Kullanıcıyı yormayan; sadece Gmail, kullanıcı adı ve şifre talep eden temiz bir kayıt ekranı tasarlandı.
* **Akıllı Dashboard & Sidebar Geçişi:** Arayüzdeki "Hoş geldin" gibi kalabalık yaratan metinleri kaldırarak kişisel bilgileri sol üstten açılan dinamik bir Sidebar (yan menü) içerisine gizledim. Böylece modern, premium bir karanlık mod (Dark Mode) şaheseri yakalandı.
* **Hata Ayıklama (Debugging) ve Çözümler:** Geliştirme sırasında karşılaşılan `exit code: 1` hatalarını ve Türkçe karakter uyumsuzluğu sorunlarını derinlemesine inceleyerek çözdüm. Veritabanı modeline `email` alanını ekleyerek backend-frontend arasındaki veri kontratını tam uyumlu hale getirdim.
* **Veritabanı Kalıcılığı (Persistence):** Geliştirme aşamasında kullanılan veritabanı yapısını "dosya" moduna geçirerek, IDE veya sunucu kapansa bile kullanıcı verilerinin disk üzerinde kalıcı olarak saklanmasını garantiledim (Daha sonra bu yapı tamamen bulut tabanlı **MongoDB** NoSQL kümesine taşınmıştır).
* **Profil Güncelleme Döngüsü:** Kullanıcının giriş yaptıktan sonra kilosunu, boyunu ve hedefini güncelleyebileceği arayüz butonlarını gerçek Java fonksiyonlarına bağlayarak dinamik veri güncellemeyi sağladım.
* **Akıllı Koç Algoritması:** Sisteme yapay zeka mantığında çalışan dinamik bir karar mekanizması ekledim. Kullanıcının antropometrik verilerine (örn: 110 kg altı/üstü) göre canlı tavsiyeler üreten ve kişiye özel günlük makro/kalori hedefleri hesaplayan iş mantığını (Business Logic) kurdum.

---

## ✨ Sistem Özellikleri & Kullanım Senaryoları

### 🔐 1. Kurumsal Çoklu Rol ve Rütbe Hiyerarşisi
* **OWNER (Salon Sahibi):** Sistem genel kontrol merkezine tam erişim sağlar. Kullanıcıları düzenleyebilir, şifre sıfırlayabilir ve veri tabanından kalıcı olarak üye silebilir.
* **PT (Personal Trainer):** Üyelerin gelişimlerini, kilo ve kas ölçülerini güncelleyebilir; ancak kurumsal güvenlik nedeniyle üye silme ve rol değiştirme yetkisi kilitlidir.
* **USER (Standart Üye):** Kendisine özel premium karanlık mod arayüzü ile günlük spor faaliyetlerini, makrolarını ve antrenmanlarını yönetir.

### 🏋️ 2. Akıllı Antrenman Seçim Matrisi (50 Master Egzersiz)
* Sistem açılışında veritabanına otomatik olarak enjekte edilen 50 temel profesyonel egzersiz.
* Kas gruplarına göre (`CHEST`, `BACK`, `SHOULDERS`, `LEGS`, `BICEPS`, `TRICEPS`, `ABS`, `CARDIO`) dinamik front-end filtreleme.

### 🍎 3. Canlı Besin & Makro İzleme İstasyonu
* Kullanıcının mevcut ağırlığına göre bilimsel olarak hesaplanan dinamik Kalori ve Protein limitleri.
* Karbonhidrat ve Yağ dengesini anlık olarak grafiksel barlara döken NoSQL veri senkronizasyonu.

---

## 🛠️ Teknolojik Altyapı (Tech Stack)

* **Backend Framework:** Spring Boot 3.x (Java)
* **Database:** MongoDB (NoSQL) / Local File Persistence
* **Data Access Layer:** Spring Data MongoDB (MongoRepository)
* **Front-End:** Vanilla JavaScript, HTML5, Premium Material Glassmorphic CSS3
* **Architecture:** RESTful API Architecture

---

## 🚀 Sistemi Yerelde Çalıştırma Talimatı

### Kurulum Adımları
1. Repoyu bilgisayarınıza klonlayın:
   ```bash
   git clone [https://github.com/memikkizik/fit-creaption.git](https://github.com/memikkizik/fit-creaption.git)