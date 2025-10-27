PROGRAM RAPORT SEDERHANA (JAVA)

Deskripsi:
Program "Raport Sederhana" ini dibuat menggunakan bahasa pemrograman Java untuk menampilkan hasil nilai siswa dalam beberapa mata pelajaran.
Program dapat menghitung rata-rata nilai, menentukan grade (A–E), dan menampilkan status kelulusan siswa (LULUS atau TIDAK LULUS).

Fitur Utama:

Menyimpan data siswa (nama dan kelas).

Menambahkan daftar mata pelajaran beserta nilai masing-masing.

Menentukan grade otomatis berdasarkan nilai:

A : ≥ 90

B : ≥ 80

C : ≥ 70

D : ≥ 60

E : < 60

Menghitung nilai rata-rata dari seluruh mata pelajaran.

Menampilkan status kelulusan berdasarkan nilai rata-rata:

LULUS jika rata-rata ≥ 70

TIDAK LULUS jika rata-rata < 70

Contoh Output Program:

=== RAPORT SEDERHANA ===
Nama Siswa: Andi Wijaya
Kelas: 12 IPA 1
-------------------------
Matematika: 85.5 (B)
Fisika: 78.0 (C)
Kimia: 82.5 (B)
Biologi: 90.0 (A)
Bahasa Indonesia: 88.5 (B)
Bahasa Inggris: 76.0 (C)
-------------------------
Rata-rata: 83.42
Grade: B
Status: LULUS


Langkah Menjalankan Program:

Simpan kode program dengan nama file: RaportSederhana.java

Buka terminal atau command prompt.

Arahkan ke folder tempat file disimpan.

Jalankan perintah berikut:

javac RaportSederhana.java
java RaportSederhana


Program akan menampilkan hasil raport di terminal atau console.

Struktur Kelas dalam Program:

Kelas MataPelajaran

Menyimpan data nama dan nilai tiap mata pelajaran.

Method getGrade() digunakan untuk menentukan grade huruf berdasarkan nilai.

Kelas RaportSederhana

Menyimpan data siswa seperti nama dan kelas.

Method tambahMapel() digunakan untuk menambahkan mata pelajaran baru.

Method hitungRataRata() berfungsi untuk menampilkan nilai per mata pelajaran, menghitung rata-rata, dan menampilkan status kelulusan.

Method getGrade(double nilai) digunakan untuk menentukan grade rata-rata keseluruhan.

Kesimpulan:
Program ini membantu menampilkan laporan nilai siswa dengan cara yang sederhana namun informatif.
Melalui pendekatan berorientasi objek (Object-Oriented Programming), setiap komponen data seperti nama siswa, daftar mata pelajaran, nilai, dan grade dapat dikelola secara terstruktur dan mudah diperluas.

Identitas Pembuat:
Nama: Dhea Suin
NIM: 076
Mata Kuliah: Teori Bahasa dan Automata
Bahasa Pemrograman: Java
Tahun: 2025