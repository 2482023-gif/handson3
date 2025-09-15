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

        int penjumlahan = num1 + num2;
        int pengurangan = num1 - num2;
        int perkalian = num1 * num2;
        int pembagian = num1 / num2; // pembagian integer
        int modulus = num1 % num2;

        System.out.println("Penjumlahan: " + penjumlahan);
        System.out.println("Pengurangan: " + pengurangan);
        System.out.println("Perkalian: " + perkalian);
        System.out.println("Pembagian (integer): " + pembagian);
        System.out.println("Sisa Bagi (modulus): " + modulus);

        // ===== PEMBAGIAN INTEGER VS FLOATING-POINT =====
        System.out.println("\n=== PEMBAGIAN INTEGER VS FLOATING-POINT ===");

        int pembagianInteger = 17 / 5;
        double pembagianFloating = 17.0 / 5;
        double pembagianCasting = (double) 17 / 5;

        System.out.println("Pembagian Integer 17 / 5 = " + pembagianInteger);
        System.out.println("Pembagian Floating 17.0 / 5 = " + pembagianFloating);
        System.out.println("Pembagian Casting (double)17 / 5 = " + pembagianCasting);

        // ===== KALKULASI PRAKTIS =====
        System.out.println("\n=== KALKULASI PRAKTIS ===");

        double panjang = 12.5, lebar = 8.3;
        double luas = panjang * lebar;
        double keliling = 2 * (panjang + lebar);

        double hargaBarang = 15.99;
        int jumlahBarang = 3;
        double totalHarga = jumlahBarang * hargaBarang;
        double pajak = totalHarga * 0.08;
        double totalDenganPajak = totalHarga + pajak;

        double celsius = 25;
        double fahrenheit = (celsius * 9 / 5) + 32;

        int totalHari = 50;
        int minggu = totalHari / 7;
        int sisaHari = totalHari % 7;

        System.out.println("Luas persegi panjang: " + luas);
        System.out.println("Keliling persegi panjang: " + keliling);
        System.out.println("Total harga (termasuk pajak): $" + String.format("%.2f", totalDenganPajak));
        System.out.println("25 Celsius = " + fahrenheit + " Fahrenheit");
        System.out.println("50 hari = " + minggu + " minggu penuh dan " + sisaHari + " hari sisa");

        // ===== KALKULASI KOMPLEKS =====
        System.out.println("\n=== KALKULASI KOMPLEKS ===");

        double kecepatan = 65.5;
        double waktu = 2.75;
        double jarak = kecepatan * waktu;

        double pokok = 1000;
        double sukuBunga = 0.05;
        int tahun = 3;
        double jumlah = pokok * Math.pow(1 + sukuBunga, tahun);

        int nilai1 = 85, nilai2 = 92, nilai3 = 78, nilai4 = 96, nilai5 = 88;
        double rataRata = (nilai1 + nilai2 + nilai3 + nilai4 + nilai5) / 5.0;

        System.out.println("Jarak = " + jarak + " km");
        System.out.println("Jumlah setelah bunga majemuk = " + String.format("%.2f", jumlah));
        System.out.println("Rata-rata nilai ujian = " + String.format("%.2f", rataRata));
    }
}
