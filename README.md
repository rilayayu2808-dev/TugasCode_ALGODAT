git clone https://github.com/rilayayu2808-dev/TugasCode_ALGODAT.git
cd TugasCode_ALGODAT/tugasAlgodat
# 📚 Algoritma dan Struktur Data (Java)
Repository ini berisi kumpulan kode Java untuk mata kuliah **Algoritma dan Struktur Data**.
Isinya dibuat sederhana supaya mudah dibaca dan dipelajari, mencakup:

- **Struktur Data**: Linked List, Stack, Queue, dan Binary Tree
- **Algoritma Sorting**: 7 metode pengurutan data

Setiap file **berdiri sendiri** dan punya method `main()`, jadi bisa langsung dijalankan tanpa setup tambahan.

| | |
|---|---|
| **Nama** | Rila Yayu Wahyuningsih |
| **NIM** | F1D02510024 |
| **Mata Kuliah** | Algoritma dan Struktur Data |
| **Bahasa** | Java |

---

## 📁 Daftar Isi

1. [Struktur Repository](#-struktur-repository)
2. [Cara Menjalankan](#️-cara-menjalankan)
3. [Struktur Data](#-struktur-data)
4. [Algoritma Sorting](#-algoritma-sorting)
5. [Perbandingan Kecepatan Sorting](#️-perbandingan-kecepatan-sorting)

---

## 🗂️ Struktur Repository

```
📦 repository
 ├── 🧱 Struktur Data
 │    ├── SimpleSinglyLinkedList.java
 │    ├── SimpleDoublyLinkedList.java
 │    ├── SimpleCircularLinkedList.java
 │    ├── SimpleStackCircular.java
 │    ├── SimpleQueueCircular.java
 │    └── SimpleBinaryTree.java
 │
 ├── 🔢 Sorting
 │    ├── SimpleBubbleSort.java
 │    ├── SimpleSelectionSort.java
 │    ├── SimpleInsertionSort.java
 │    ├── SimpleShellSort.java
 │    ├── SimpleMergeSort.java
 │    ├── SimpleQuickSort.java
 │    └── SimpleHeapSort.java
 │
 └── 📄 README.md
```

---

## ▶️ Cara Menjalankan

**Syarat:** sudah terpasang [JDK](https://www.oracle.com/java/technologies/downloads/) (Java 8 atau lebih baru).

**1. Clone repository**

```bash
git clone https://github.com/USERNAME/NAMA-REPO.git
cd NAMA-REPO
```

**2. Compile file yang ingin dicoba** (contoh: Bubble Sort)

```bash
javac SimpleBubbleSort.java
```

**3. Jalankan**

```bash
java SimpleBubbleSort
```

> 💡 Mau compile semua sekaligus? Pakai `javac *.java`

---

## 🧱 Struktur Data

### 1. Linked List

Linked list adalah kumpulan **node** yang saling tersambung, mirip gerbong kereta.
Setiap node menyimpan **data** dan **penunjuk (pointer)** ke node lain.

| File | Jenis | Penjelasan |
|------|-------|------------|
| `SimpleSinglyLinkedList.java` | Singly | Setiap node hanya tahu node **berikutnya** (`next`). Ujungnya `null`. |
| `SimpleDoublyLinkedList.java` | Doubly | Setiap node tahu node **sebelumnya** (`prev`) dan **berikutnya** (`next`), jadi bisa dibaca maju dan mundur. |
| `SimpleCircularLinkedList.java` | Circular | Node terakhir tersambung kembali ke node pertama (`head`), membentuk lingkaran. |

```
Singly   :  10 -> 20 -> 30 -> null

Doubly   :  null <-> 10 <-> 20 <-> 30 <-> null

Circular :  10 -> 20 -> 30 -> (kembali ke 10)
```

**Operasi yang tersedia (Singly dan Circular):**

| Operasi | Penjelasan |
|---------|------------|
| `tambah(data)` | Menambah data di **akhir** list |
| `tambah(data, posisi)` | Menyisipkan data di **posisi** (indeks) tertentu |
| `hapus(data)` | Menghapus node berdasarkan **nilai** datanya |
| `hapus(data, posisi)` | Menghapus node berdasarkan **posisi** (indeks) |
| `cetak()` | Menampilkan seluruh isi list |

**Catatan khusus Doubly Linked List:**
- `tambah(data, posisi)`: `posisi = 0` berarti di **awal**, `posisi = -1` berarti di **akhir**, dan angka lainnya berarti di **tengah**.
- `hapus(posisi)`: menghapus berdasarkan posisi (`0` = awal, `-1` = akhir).
- Ada `cetakMaju()` dan `cetakMundur()`.

**Contoh output (Singly Linked List):**

```
10 -> 20 -> 30 -> null      ← setelah tambah 10, 20, 30
10 -> 30 -> null            ← setelah hapus(20)
10 -> 25 -> 30 -> null      ← setelah tambah(25, 1)
10 -> 30 -> null            ← setelah hapus(0, 1)
```

---

### 2. Stack (Tumpukan)

📄 `SimpleStackCircular.java`

Stack bekerja dengan prinsip **LIFO** (*Last In, First Out*): **yang terakhir masuk, pertama keluar**.
Bayangkan tumpukan piring: kamu mengambil piring dari atas.

Pada kode ini, stack dibuat dengan **Circular Linked List**.

| Operasi | Penjelasan |
|---------|------------|
| `push(data)` | Menaruh data di **puncak** stack |
| `pop()` | Mengambil dan menghapus data di puncak |
| `peek()` | Melihat data di puncak **tanpa** menghapusnya |
| `cetak()` | Menampilkan isi stack |

```
push(10), push(20), push(30)

   puncak →  30
             20
             10
```

---

### 3. Queue (Antrian)

📄 `SimpleQueueCircular.java`

Queue bekerja dengan prinsip **FIFO** (*First In, First Out*): **yang pertama masuk, pertama keluar**.
Bayangkan antrian di kasir: yang datang duluan dilayani duluan.

Pada kode ini, queue dibuat dengan **Circular Linked List**.

| Operasi | Penjelasan |
|---------|------------|
| `enqueue(data)` | Menambah data di **belakang** antrian |
| `dequeue()` | Mengambil dan menghapus data dari **depan** antrian |
| `depan()` | Melihat data paling depan tanpa menghapusnya |
| `cetak()` | Menampilkan isi antrian |

```
enqueue(10), enqueue(20), enqueue(30)

   depan →  10  20  30  ← belakang
```

> Jika stack atau queue sudah kosong lalu di-`pop()` / `dequeue()`, program menampilkan pesan `Stack kosong` / `Queue kosong`.

---

### 4. Binary Tree (Pohon Biner)

📄 `SimpleBinaryTree.java`

Binary tree adalah struktur data berbentuk **pohon**, di mana setiap node punya **maksimal 2 anak**: kiri dan kanan.
Kode ini adalah **Binary Search Tree (BST)** dengan aturan:

- Nilai **lebih kecil** dari node → masuk ke **kiri**
- Nilai **lebih besar** dari node → masuk ke **kanan**

```
          50
         /  \
       30    70
      /  \   /  \
    20   40 60   80
```

| Operasi | Penjelasan |
|---------|------------|
| `tambah(data)` | Menambah data ke tree sesuai aturan BST |
| `cari(data)` | Mengecek apakah data ada di tree (`true` / `false`) |
| `preorder()` | Kunjungi urutan: **Akar → Kiri → Kanan** |
| `inorder()` | Kunjungi urutan: **Kiri → Akar → Kanan** (hasilnya **terurut**) |
| `postorder()` | Kunjungi urutan: **Kiri → Kanan → Akar** |

**Contoh output:**

```
Preorder  : 50 30 20 40 70 60 80
Inorder   : 20 30 40 50 60 70 80
Postorder : 20 40 30 60 80 70 50
Cari 60   : true
Cari 65   : false
```

---

## 🔢 Algoritma Sorting

Sorting adalah proses **mengurutkan data** (di sini dari kecil ke besar).
Program sorting memakai data contoh yang sama:

```
[45, 12, 78, 33, 9, 56, 21]
```

Program Bubble, Selection, Insertion, Shell, Merge, dan Quick juga menghitung dua hal:

- **Jumlah Perbandingan**: berapa kali dua data dibandingkan
- **Jumlah Pertukaran**: berapa kali data dipindah atau ditukar

| File | Algoritma | Cara Kerja Singkat |
|------|-----------|--------------------|
| `SimpleBubbleSort.java` | **Bubble Sort** | Bandingkan dua data bersebelahan, tukar jika urutannya salah. Ulangi sampai tidak ada yang perlu ditukar. |
| `SimpleSelectionSort.java` | **Selection Sort** | Cari data **terkecil**, taruh di posisi paling depan. Ulangi untuk sisanya. |
| `SimpleInsertionSort.java` | **Insertion Sort** | Ambil satu data, **sisipkan** ke posisi yang tepat di bagian yang sudah urut (seperti menyusun kartu di tangan). |
| `SimpleShellSort.java` | **Shell Sort** | Insertion Sort yang membandingkan data berjarak jauh (gap) dulu, lalu gap-nya diperkecil. |
| `SimpleMergeSort.java` | **Merge Sort** | **Bagi** data jadi dua bagian terus-menerus, urutkan, lalu **gabungkan** kembali. |
| `SimpleQuickSort.java` | **Quick Sort** | Pilih satu **pivot**, pisahkan data yang lebih kecil ke kiri dan yang lebih besar ke kanan, ulangi untuk tiap bagian. |
| `SimpleHeapSort.java` | **Heap Sort** | Susun data jadi **heap** (pohon dengan nilai terbesar di puncak), lalu ambil yang terbesar satu per satu ke belakang. |

**Contoh output (Bubble Sort):**

```
Data Awal : [45, 12, 78, 33, 9, 56, 21]
Hasil     : [9, 12, 21, 33, 45, 56, 78]
Jumlah Perbandingan : 20
Jumlah Pertukaran   : 12
```

### 🔍 Contoh Singkat Bubble Sort

Data: `[5, 3, 8, 1]`

```
Putaran 1:  [5, 3, 8, 1] → [3, 5, 8, 1] → [3, 5, 8, 1] → [3, 5, 1, 8]   (8 sampai di ujung)
Putaran 2:  [3, 5, 1, 8] → [3, 5, 1, 8] → [3, 1, 5, 8]                   (5 sampai di tempatnya)
Putaran 3:  [3, 1, 5, 8] → [1, 3, 5, 8]                                  (selesai ✅)
```

### 🧪 Hasil pada Data Contoh

Hasil menjalankan tiap program dengan data `[45, 12, 78, 33, 9, 56, 21]`:

| Algoritma | Perbandingan | Pertukaran |
|-----------|:------------:|:----------:|
| Bubble Sort | 20 | 12 |
| Selection Sort | 21 | 2 |
| Insertion Sort | 16 | 12 |
| Shell Sort | 17 | 12 |
| Merge Sort | 14 | 20 |
| Quick Sort | 13 | 13 |

> Angka bisa berbeda jika data atau urutan awalnya diganti.
> Pada Merge Sort, "pertukaran" berarti jumlah penulisan ulang data ke array.

---

## ⏱️ Perbandingan Kecepatan Sorting

`n` = jumlah data. Semakin kecil kompleksitasnya, semakin cepat untuk data yang banyak.

| Algoritma | Best | Average | Worst | Stable? |
|-----------|------|---------|-------|:-------:|
| Bubble Sort | O(n) | O(n²) | O(n²) | ✅ |
| Selection Sort | O(n²) | O(n²) | O(n²) | ❌ |
| Insertion Sort | O(n) | O(n²) | O(n²) | ✅ |
| Shell Sort | O(n log n) | tergantung gap | O(n²) | ❌ |
| Merge Sort | O(n log n) | O(n log n) | O(n log n) | ✅ |
| Quick Sort | O(n log n) | O(n log n) | O(n²) | ❌ |
| Heap Sort | O(n log n) | O(n log n) | O(n log n) | ❌ |

**Penjelasan istilah:**

- **Best**: kondisi paling menguntungkan (misalnya data sudah urut)
- **Worst**: kondisi paling buruk (misalnya data terbalik)
- **Stable**: data dengan nilai sama tetap berada di urutan aslinya setelah diurutkan

**Kesimpulan singkat:**

- 🐢 **Bubble, Selection, Insertion**: mudah dipahami, cocok untuk data **sedikit**.
- 🚀 **Merge, Quick, Heap**: jauh lebih cepat untuk data **banyak**.
- ⚖️ **Shell**: jalan tengah, versi Insertion Sort yang lebih cepat.

---

## 🎯 Tujuan

Repository ini dibuat untuk **belajar dan tugas kuliah**.
Kodenya sengaja dibuat sederhana dan mudah dibaca, bukan untuk dipakai di aplikasi production.

## 📄 Lisensi

Bebas dipakai untuk belajar.
