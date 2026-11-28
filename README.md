# Iris Veri Seti Üzerinde PCA ve AOP ile İzleme

Bu proje, Iris veri seti üzerinde **Temel Bileşenler Analizi (PCA)** uygular ve işlem sürecini **Aspect Oriented Programming (AOP)** yaklaşımıyla izler, loglar ve performans açısından analiz eder. Proje Java, Spring Boot ve AspectJ kullanılarak geliştirilmiştir.

## Grup Üyeleri

| Ad Soyad | Öğrenci No | Sorumluluk |
|---|---|---|
| Zenan Yıldız | (1250505005) | Veri yükleme, ön işleme, PCA, görselleştirme |
| (Tuğçe Yeniay) | (1250505028) | AOP, loglama, hata yönetimi, performans metrikleri |

## İçindekiler

1. [Projenin Amacı](#projenin-amacı)
2. [Veri Seti](#veri-seti)
3. [Kullanılan Teknolojiler](#kullanılan-teknolojiler)
4. [Proje Yapısı](#proje-yapısı)
5. [Kurulum ve Çalıştırma](#kurulum-ve-çalıştırma)
6. [PCA Uygulaması](#pca-uygulaması)
7. [Sonuçlar ve Görseller](#sonuçlar-ve-görseller)
8. [AOP Katmanı](#aop-katmanı)
9. [Lisans ve Notlar](#notlar)

## Projenin Amacı

Projenin iki temel hedefi vardır:

1. **Makine öğrenmesi:** 4 boyutlu Iris verisini, bilgi kaybını en aza indirerek 2 boyuta indirgemek ve sonucu görselleştirmek.
2. **Yazılım mühendisliği:** Bu işlem adımlarını, asıl iş kodunu değiştirmeden AOP ile izlemek. Bu kapsamda süre ölçümü, veri doğrulama, loglama, hata yönetimi ve performans metrikleri toplama işlemleri aspect'ler aracılığıyla yapılır.

## Veri Seti

Iris veri seti 150 çiçek örneğinden oluşur. Her örnek 4 ölçüm (santimetre) ve 1 tür etiketi içerir.

| Özellik | Açıklama |
|---|---|
| `sepal_length` | Çanak yaprak uzunluğu |
| `sepal_width` | Çanak yaprak genişliği |
| `petal_length` | Taç yaprak uzunluğu |
| `petal_width` | Taç yaprak genişliği |
| `species` | Tür: setosa, versicolor, virginica (her birinden 50 örnek) |

Dosya: `src/main/resources/iris.csv`

## Kullanılan Teknolojiler

| Amaç | Teknoloji |
|---|---|
| Dil | Java 17+ |
| Çatı | Spring Boot 3.5 |
| AOP | Spring AOP (AspectJ anotasyonları) |
| Matris işlemleri, PCA | Apache Commons Math 3.6.1 |
| Grafik | XChart 3.8.8 |
| Loglama | Logback |
| Derleme | Maven |

## Proje Yapısı

```
iris-pca-aop/
├── pom.xml
├── README.md
├── pca_scatter.png
├── pca_scree.png
└── src/main/
    ├── java/com/odev/
    │   ├── Application.java
    │   ├── model/        IrisData, PcaResult
    │   ├── service/      DataLoaderService, PreprocessingService,
    │   │                 PcaService, VisualizationService
    │   ├── aop/          Timed, ValidateData, aspect sınıfları, MetricsRegistry   (TODO)
    │   └── exception/    DataValidationException, PcaProcessException
    └── resources/
        └── iris.csv
```

## Kurulum ve Çalıştırma

### Gereksinimler

- JDK 17 veya üstü
- Maven (IntelliJ IDEA ile birlikte gelir)

### Adımlar

```bash
git clone https://github.com/KULLANICI_ADI/iris-pca-aop.git
cd iris-pca-aop
mvn clean compile
mvn spring-boot:run
```

IntelliJ IDEA ile çalıştırmak için projeyi açın, `Application.java` dosyasındaki `main` metodunun yanındaki yeşil ▶ butonuna basın.

Program çalışınca proje klasöründe `pca_scatter.png` ve `pca_scree.png` dosyaları oluşur.

## PCA Uygulaması

PCA adımları `PcaService` sınıfında uygulanmıştır:

1. **Standardizasyon (`PreprocessingService`):** Her sütun ortalaması 0, standart sapması 1 olacak şekilde ölçeklenir (z-score).
2. **Kovaryans matrisi:** Standardize veriden 4x4 kovaryans matrisi hesaplanır.
3. **Özdeğer ve özvektör ayrışımı:** Kovaryans matrisi için özdeğerler ve özvektörler bulunur.
4. **Sıralama:** Özdeğerler büyükten küçüğe sıralanır. Özvektörler temel bileşenleri (PC1, PC2, ...) oluşturur.
5. **Projeksiyon:** Veri, ilk 2 özvektörün oluşturduğu eksenlere yansıtılır (150x4 → 150x2).

### Doğrulama

Standardize edilmiş Iris verisi için elde edilen sonuçlar literatürdeki değerlerle uyumludur:

| Bileşen | Özdeğer | Açıklanan Varyans |
|---|---|---|
| PC1 | 2,9185 | %72,96 |
| PC2 | 0,9140 | %22,85 |
| PC3 | 0,1468 | %3,67 |
| PC4 | 0,0207 | %0,52 |

- PC1 ve PC2 birlikte varyansın yaklaşık **%95,8**'ini açıklar.
- Özdeğerler toplamı **4**'tür (standardize veride özellik sayısına eşittir).

## Sonuçlar ve Görseller

### PC1 - PC2 Dağılım Grafiği

![PCA Scatter](pca_scatter.png)

Setosa türü diğer iki türden net biçimde ayrılırken, versicolor ve virginica kısmen iç içe geçmiştir.

### Scree Plot (Açıklanan Varyans)

![PCA Scree](pca_scree.png)

İlk iki bileşen bilginin büyük bölümünü taşıdığı için 2 boyuta indirgeme anlamlıdır.

## AOP Katmanı

> TODO: Bu bölüm AOP kodları tamamlandıktan sonra doldurulacak.

Planlanan aspect'ler:

| Aspect | Görevi |
|---|---|
| `PerformanceAspect` | Metod çağrı sürelerini ölçer, performans metriklerini toplar |
| `LoggingAspect` | İşlem adımlarını loglar |
| `ValidationAspect` | Veri doğrulama kontrollerini yapar (boş, NaN, tutarsız satır) |
| `ExceptionAspect` | Hataları yakalar ve loglar |

Eklenecekler: AOP kavramları (aspect, advice, pointcut, join point) açıklaması, performans tablosu, örnek log çıktıları, hata senaryoları.

## Notlar

- Bu proje bir ders ödevi kapsamında hazırlanmıştır.
- Proje, 2 kişilik grup tarafından geliştirilmiştir.
