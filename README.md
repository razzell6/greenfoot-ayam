# Ayam Pulang Kandang

Game arcade 2D berbasis cerita, dibuat dengan Java dan Greenfoot. Kluk, seekor anak ayam, terpisah dari induknya di pasar. Pemain menuntunnya menyeberangi jalan raya yang makin ramai di lima level sampai ia pulang ke kandang.

**Konteks:** tugas mata kuliah Pemrograman Berorientasi Objek (PBO), Semester 3, 2026

<!-- Tambahkan GIF gameplay 10 sampai 15 detik di sini, dan satu screenshot layar cerita. -->

## Cara bermain

| Tombol | Fungsi |
|---|---|
| Panah atau W A S D | Gerakkan Kluk |
| Spasi | Mulai, lanjutkan cerita, atau main lagi |
| M | Kembali ke menu (setelah game over atau menang) |

- Sampai ke kandang di sisi atas layar menyelesaikan level dan memberi 10 poin dikali nomor level.
- Kluk punya 3 nyawa. Tertabrak mengurangi satu nyawa, mengembalikan Kluk ke titik awal, dan memberi kebal sebentar. Nyawa habis berarti game over.
- Naik level memulihkan satu nyawa. Menyelesaikan level 5 memberi bonus 25 poin per nyawa tersisa.
- Skor tertinggi tersimpan selama game berjalan.

### Level

| Level | Nama | Yang berubah |
|---|---|---|
| 1 | Pasar Sore | Mobil, truk, dan motor |
| 2 | Jalan Desa | Sepeda mulai muncul |
| 3 | Hujan Deras | Hujan dan bus mulai muncul |
| 4 | Malam Sepi | Ambulans bersirene mulai muncul |
| 5 | Fajar di Kandang | Level terakhir |

Tiap level menambah kecepatan dan kepadatan kendaraan. Sebelum tiap level ada layar cerita dengan teks yang muncul huruf demi huruf.

### Item

| Item | Efek | Poin |
|---|---|---|
| Jagung | Hanya poin | 5 |
| Telur Perisai | Kebal tabrakan sekitar 5 detik | 10 |
| Sepatu | Kluk berlari lebih cepat sekitar 6 detik | 10 |
| Jam Pasir | Semua kendaraan melambat sekitar 5 detik | 10 |
| Hati | Tambah satu nyawa (maksimal 3). Muncul hanya bila nyawa belum penuh. | 15 |

## Menjalankan

1. Pasang [Greenfoot](https://www.greenfoot.org/download) versi 3.9.0 (versi yang dipakai saat pengembangan).
2. Buka Greenfoot, pilih **Scenario > Open**, lalu pilih folder proyek ini.
3. Klik **Compile**, lalu **Run**.

## Konsep OOP yang dipakai

| Konsep | Di mana |
|---|---|
| Abstraction | `Kendaraan` dan `Item` adalah kelas abstrak dengan method abstrak yang wajib diisi subclass |
| Inheritance dan overriding | Enam kendaraan (`Mobil`, `Truk`, `Motor`, `Sepeda`, `Bus`, `Ambulans`) mewarisi `Kendaraan`. Lima item (`Jagung`, `TelurPerisai`, `Sepatu`, `JamPasir`, `Hati`) mewarisi `Item` dan mengisi nama gambar, suara, poin, dan efeknya sendiri. |
| Polymorphism | `Ayam` memanggil `item.diambil()` pada objek `Item` tanpa tahu jenisnya. `JalanWorld` membuat objek `Kendaraan` dari jenis yang dipilih acak menurut level. |
| Template method | `Kendaraan.animasi()` dan `Item.getWarna()` kosong atau berisi nilai bawaan, dan hanya di-override bila perlu. Contoh: `Ambulans` mengedipkan lampu sirene lewat `animasi()`. |
| Overloading | Constructor `Kendaraan`, `Item`, dan `Teks`, serta `Teks.ubah`, `Ayam.gerak` (3 versi), `Ayam.beriPerisai`, `Ayam.beriSepatu`, `JalanWorld.tambahSkor`, `kurangiNyawa`, `efekBulu`, `mulaiCerita`, `mulaiGame`, dan `tambahKendaraan` |
| Encapsulation | Keadaan permainan seperti `nyawa`, `skor`, `perisai`, dan `kecepatan` bersifat `private` dan diubah lewat method |

## Struktur kelas

```
Actor
 ├─ Ayam                 pemain: input, animasi langkah, nyawa, efek item
 ├─ Kendaraan (abstract)
 │   ├─ Mobil, Truk, Motor
 │   └─ Sepeda, Bus, Ambulans
 ├─ Item (abstract)
 │   └─ Jagung, TelurPerisai, Sepatu, JamPasir, Hati
 ├─ Hud                  nyawa, skor, level, penanda item aktif
 ├─ Hujan                efek hujan level 3
 ├─ Partikel             percikan bulu saat tertabrak atau mengambil item
 ├─ Teks, TeksMelayang   tulisan di layar dan skor melayang
World
 └─ JalanWorld           lima scene, level, spawn kendaraan dan item, musik
```

`JalanWorld` mengatur lima scene: Menu, Gameplay, Cerita, Game Over, dan Menang. Dunia dibuat tanpa batas (`super(600, 600, 1, false)`) agar kendaraan masuk dari luar layar.

## Detail implementasi

- Kendaraan yang berada di lajur yang sama saling menunggu, jadi tidak menembus satu sama lain (`Kendaraan.terhalang`). Kendaraan yang muncul menimpa kendaraan lain langsung dibatalkan.
- HUD hanya digambar ulang bila ada nilai yang berubah.
- Item melayang pelan, berkedip dua detik terakhir, lalu hilang. Paling banyak tiga item ada di layar.
- Jam Pasir melambatkan kendaraan dengan melewati gerakan setiap frame genap.

## Catatan pengembangan

Logika dasar permainan, struktur pewarisan kelas, dan aturan gameplay saya susun sendiri. Penyempurnaan komponen tambahan dan debugging dikerjakan dengan bantuan AI.

## Aset

Seluruh gambar dan suara dibuat dengan bantuan AI.

## Penulis

Hafidz Raharjo, Sistem Informasi, Universitas Negeri Semarang.
Kontak: hafidzraharjo123@gmail.com
