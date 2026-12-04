STRUKTUR PROJECT PERPUSTAKAAN

Perpustakaan/
├── src/
│   ├── frontend/   -> package Java untuk tampilan/form aplikasi
│   └── backend/    -> package Java untuk koneksi database dan proses data
├── lib/            -> tempat menyimpan file MySQL Connector JAR
└── README_STRUKTUR.txt

MENARUH MYSQL CONNECTOR:
1. Download MySQL Connector/J dalam format ZIP.
2. Extract ZIP tersebut.
3. Buka folder hasil extract.
4. Cari file bernama seperti mysql-connector-j-9.x.x.jar
   (angka versinya dapat berbeda).
5. Salin file .jar tersebut ke folder Perpustakaan/lib/.

MENAMBAHKAN JAR KE NETBEANS:
1. Buka project Perpustakaan di NetBeans.
2. Pada Projects, klik kanan Libraries.
3. Pilih Add JAR/Folder.
4. Buka folder Perpustakaan/lib.
5. Pilih file mysql-connector-j-....jar, lalu Open.
6. Pastikan connector muncul di bawah Libraries.

CATATAN:
- Tambahkan file .jar, bukan file ZIP.
- Buat package frontend dan backend melalui Source Packages >
  klik kanan > New > Java Package.
- Kerangka ini belum berisi kode aplikasi.
