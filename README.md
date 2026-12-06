# HashMap Manual

Implementasi HashMap generik di Java menggunakan array sebagai tabel bucket dan linked list buatan sendiri untuk menangani collision. Setiap key dipetakan ke bucket berdasarkan `hashCode()`. Jika beberapa key menempati bucket yang sama, `equals()` membedakan entri di dalam linked list.

Kapasitas awalnya 16 bucket. Saat penambahan entri akan membuat tabel terisi lebih dari 75%, kapasitas digandakan dan semua entri dipindahkan ke bucket yang sesuai. Dengan distribusi hash yang baik, `get` dan `remove` rata-rata O(1), sedangkan `put` rata-rata O(1) secara amortisasi.

## Menjalankan demo

Gunakan JDK 8 atau lebih baru. Jalankan dari folder proyek.

```sh
javac -d out src/HashMapManual.java src/Main.java
java -cp out Main
```

Demo memasukkan `Aa` dan `BB`, dua key berbeda dengan hash yang sama. Setelah itu program memperbarui nilai `Aa`, menghapus `BB`, dan mencetak jumlah entri yang tersisa.

| Operasi | Perilaku |
| --- | --- |
| `put(key, value)` | Menyimpan entri atau mengganti nilai key yang sama. Hasilnya nilai lama atau `null`. |
| `get(key)` | Mengembalikan nilai yang tersimpan atau `null`. |
| `remove(key)` | Menghapus entri dan mengembalikan nilai lama, atau `null` jika key tidak ada. |
| `containsKey(key)` | Memeriksa keberadaan key, termasuk ketika nilainya `null`. |
| `size()` | Mengembalikan jumlah entri. |

Key dan value boleh bernilai `null`. Untuk membedakan key yang tidak ada dari key yang menyimpan nilai `null`, gunakan `containsKey`.

## Kelompok 5

| Nama | NIM |
| --- | --- |
| Azizah Alya | 11251011 |
| Desy Adelina R | 11251015 |
| Evi Juarsa | 11251045 |
| Maelinda Safiraiidah | 11251053 |
| Nayla Fitri | 11251077 |
