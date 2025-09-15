public class MathOperationsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operasi Matematika
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk berlatih
         * operator aritmatika dan memahami berbagai operasi numerik.
         */

        // ===== OPERATOR ARITMATIKA DASAR =====
        System.out.println("=== OPERATOR ARITMATIKA DASAR ===");

        int num1 = 25, num2 = 4;

        int tambah = num1 + num2;
        int kurang = num1 - num2;
        int kali = num1 * num2;
        int bagi = num1 / num2;       // pembagian integer
        int sisa = num1 % num2;       // modulus

        System.out.println("Penjumlahan: " + tambah);
        System.out.println("Pengurangan: " + kurang);
        System.out.println("Perkalian: " + kali);
        System.out.println("Pembagian (integer): " + bagi);
        System.out.println("Sisa bagi: " + sisa);

        // ===== PEMBAGIAN INTEGER VS FLOATING-POINT =====
        System.out.println("\n=== PEMBAGIAN INTEGER VS FLOATING-POINT ===");

        int pembagianInt = 17 / 5;
        double pembagianFloat1 = 17.0 / 5;
        double pembagianFloat2 = (double) 17 / 5;

        System.out.println("Pembagian integer 17 / 5 = " + pembagianInt);
        System.out.println("Pembagian floating-point 17.0 / 5 = " + pembagianFloat1);
        System.out.println("Pembagian casting (double)17 / 5 = " + pembagianFloat2);

        // ===== KALKULASI PRAKTIS =====
        System.out.println("\n=== KALKULASI PRAKTIS ===");

        double panjang = 12.5, lebar = 8.3;
        double luas = panjang * lebar;
        double keliling = 2 * (panjang + lebar);

        double hargaBarang = 15.99;
        int jumlahBarang = 3;
        double pajak = 0.08;
        double totalHarga = jumlahBarang * hargaBarang * (1 + pajak);

        double celsius = 25;
        double fahrenheit = (celsius * 9 / 5) + 32;

        int hari = 50;
        int minggu = hari / 7;
        int sisaHari = hari % 7;

        System.out.println("Luas persegi panjang: " + luas);
        System.out.println("Keliling persegi panjang: " + keliling);
        System.out.printf("Total harga belanja (termasuk pajak): $%.2f%n", totalHarga);
        System.out.println("Suhu 25°C = " + fahrenheit + "°F");
        System.out.println("50 hari = " + minggu + " minggu penuh dan " + sisaHari + " hari");

        // ===== KALKULASI KOMPLEKS =====
        System.out.println("\n=== KALKULASI KOMPLEKS ===");

        double kecepatan = 65.5, waktu = 2.75;
        double jarak = kecepatan * waktu;

        double pokok = 1000, sukuBunga = 0.05;
        int tahun = 3;
        double jumlah = pokok * Math.pow(1 + sukuBunga, tahun);

        int n1 = 85, n2 = 92, n3 = 78, n4 = 96, n5 = 88;
        double rataRata = (n1 + n2 + n3 + n4 + n5) / 5.0;

        System.out.println("Jarak = " + jarak + " km");
        System.out.printf("Jumlah akhir bunga majemuk = %.2f%n", jumlah);
        System.out.println("Rata-rata nilai = " + rataRata);
    }
}