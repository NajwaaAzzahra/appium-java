Feature: Akses dashboard menggunakan JWT token

    @aksesDashboard
    Scenario Outline: Pengguna mengakses dashboard 
        Given Pengguna memiliki token JWT yang valid
        And Pengguna membuka domain utama
        When Pengguna menginpukan token ke local storage
        And Pengguna masuk halaman dashboard
        Then Halaman dashboard berhasil ditampilkan

