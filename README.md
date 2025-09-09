# PBO-Post-Test-1
<br/> **Nama: Fikri Abiyyu Rahman**
<br/> **NIM: 2409116063**
<br/>
<br/> Program Bank Sampah adalah aplikasi sederhana berbasis Java yang memungkinkan pengelolaan data sampah secara digital. Pada program ini menerapkan konsep CRUD (Create, Read, Update, Delete) untuk mengelola data jenis dan berat sampah yang disimpan dalam sistem.

# Alur Program
Program ini dirancang dengan menggunakan perulangan agar dapat memastikan pengguna dapat berinteraksi tanpa harus menjalankan program berulang kali setiap kali telah menyelesaikan satu operasi.

## Tampilan Menu Utama
<br/> <img width="550" height="281" alt="image" src="https://github.com/user-attachments/assets/cab8120d-b806-42ec-b959-5d031b646fe8" />
<br/> 
<br/> Pengguna diberikan kebebasan untuk memilih operasi yang diinginkan dengan memasukkan angka 1 sampai 5. Sistem akan memvalidasi input tersebut untuk memastikan hanya angka yang acceptable yang diproses.

## Mekanisme Penambahan Data (Create)
<br/> <img width="582" height="411" alt="image" src="https://github.com/user-attachments/assets/749a3659-f531-4b16-894e-c7685657ec33" />
<br/>
<br/> Pada opsi ini, program akan melakukan proses inputasi data. Pertama, sistem akan meminta jenis sampah (Organik atau anorganik). Kemudian, program akan meminta berat dari sampah yang kita masukkan, disini pengguna tidak perlu menambahkan satuan hanya cukup angkanya, karena secara otomatis program menambahkan satuan "Kg".

<br/> Setelah data telah berhasil dimasukkan, sistem akan memberikan konfirmasi bahw data telah berhasil dimasukkan.

## Mekanisme Penampilan Data (Read)
<br/> <img width="572" height="477" alt="image" src="https://github.com/user-attachments/assets/1b342747-9231-4a34-b079-9e97ef237996" />
<br/>
<br/> Pada opsi ini, akan terdapat dua skenario berbeda berdasarkan kondisi data. Jika belum ada data yang tersimpan, program secara sopan menginformasikan bahwa "Belum ada data sampah yang tersimpan."

<br/> Jika data tersedia, program menampilkannya dalam format tabel yang rapi dan mudah dibaca. Setiap data diberi nomor urut, diikuti dengan jenis sampah, dan beratnya. Penyajian data seperti ini memudahkan pengguna untuk memindai informasi dengan cepat dan melakukan evaluasi terhadap data yang dimiliki.

## Mekanisme Pembaruan Data (Update)
<br/> <img width="713" height="366" alt="image" src="https://github.com/user-attachments/assets/f27d9a07-c8dd-4fd5-a7a6-12b7a3972966" />
<br/>
<br/> Untuk mengubah data yang sudah ada, program pertama-tama menunjukkan semua data yang tersimpan, sehingga pengguna dapat memilih dengan tepat data mana yang ingin dimodifikasi. Setelah pengguna memilih nomor data, program menampilkan data yang akan diubah sebagai konfirmasi visual. Berikutnya program akan meminta jenis sampah baru dan berat sampah yang baru, jika tetap sama bisa diberikan nilai yang sama seperti sebelumnya saja.

## Mekanisme Penghapusan Data (Delete)
<br/> <img width="918" height="613" alt="image" src="https://github.com/user-attachments/assets/7f88d14d-75e3-4ee3-b055-ff42c2b6d208" />
<br/>
<br/> Fitur ini dibuat secara hati-hati. Program tidak langsung menghapus data yang dipilih, melainkan menampilkan data tersebut terlebih dahulu dan meminta konfirmasi dari pengguna. Langkah ini penting untuk mencegah penghapusan data yang tidak disengaja. Pengguna diberikan opsi untuk membatalkan penghapusan jika ternyata memilih data yang salah.

## Mekanisme Keluar dari Program
<br/> <img width="954" height="479" alt="image" src="https://github.com/user-attachments/assets/3bbe8ccf-70c7-4bac-88b1-fc570200f056" />
<br/>
<br/> Opsi ini dirancang untuk keluar dari program dengan hanya memilih opsi keluar yang ada pada tampilan menu.
