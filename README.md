# FCFS CPU Zamanlama Simülasyonu

UYB207 İşletim Sistemleri dersi final projesi.

## Proje Hakkında

Bu proje, işletim sistemlerindeki CPU zamanlama algoritmalarından biri olan **FCFS (First Come First Served – Önce Gelen Önce Çalışır)** algoritmasını Java ile simüle eder.

Süreçler CPU'ya geliş sırasına göre alınır ve bir süreç bitmeden diğeri başlamaz. Program her süreç için şunları hesaplar:

- Başlama ve bitiş zamanı
- Dönüş süresi = Bitiş zamanı − Varış zamanı
- Bekleme süresi = Dönüş süresi − CPU çalışma süresi

Sonuçta Gantt şeması, süreç tablosu ve ortalama süreler ekrana yazdırılır.

## Kullanılan Süreçler

| Süreç | Varış Zamanı | CPU Süresi |
|-------|--------------|------------|
| P1    | 0            | 8          |
| P2    | 1            | 4          |
| P3    | 2            | 9          |
| P4    | 3            | 5          |

## Çalıştırma

```
javac FCFSSimulasyonu.java
java FCFSSimulasyonu
```

## Örnek Çıktı

```
=== ISLETIM SISTEMLERI: FCFS SIMULASYONU ===

Gantt Semasi:
| P1 | P2 | P3 | P4 |
0    8    12   21   26

Surec   Varis   Sure    Bitis   Donus   Bekleme
P1      0       8       8       8       0
P2      1       4       12      11      7
P3      2       9       21      19      10
P4      3       5       26      23      18

Ortalama Bekleme Suresi: 8.75
Ortalama Donus Suresi  : 15.25
```

## Dil

Java
