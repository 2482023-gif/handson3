public class ComparisonOperationsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operasi Perbandingan
         */

        // ===== PERBANDINGAN NUMERIK DASAR =====
        System.out.println("=== PERBANDINGAN NUMERIK DASAR ===");

        int firstNum = 25, secondNum = 18;
        System.out.println("firstNum > secondNum: " + (firstNum > secondNum));
        System.out.println("firstNum < secondNum: " + (firstNum < secondNum));
        System.out.println("firstNum >= secondNum: " + (firstNum >= secondNum));
        System.out.println("firstNum <= secondNum: " + (firstNum <= secondNum));
        System.out.println("firstNum == secondNum: " + (firstNum == secondNum));
        System.out.println("firstNum != secondNum: " + (firstNum != secondNum));

        // ===== PERBANDINGAN FLOATING-POINT =====
        System.out.println("\n=== PERBANDINGAN FLOATING-POINT ===");

        double price1 = 19.99, price2 = 20.0;
        System.out.println("price1 < price2 (lebih murah?): " + (price1 < price2));
        System.out.println("Perbedaan harga < 1.0: " + (Math.abs(price1 - price2) < 1.0));

        double sum = 0.1 + 0.2;
        System.out.println("0.1 + 0.2 == 0.3? " + (sum == 0.3));
        System.out.println("Nilai sebenarnya dari 0.1 + 0.2: " + sum);

        // ===== PERBANDINGAN KARAKTER =====
        System.out.println("\n=== PERBANDINGAN KARAKTER ===");

        char letter1 = 'A', letter2 = 'B';
        System.out.println("letter1 < letter2: " + (letter1 < letter2));
        System.out.println("Huruf kecil 'a' > huruf besar 'A'? " + ('a' > 'A'));
        char digit = '5';
        System.out.println("digit antara '0' dan '9': " + (digit >= '0' && digit <= '9'));

        // ===== PERBANDINGAN STRING =====
        System.out.println("\n=== PERBANDINGAN STRING ===");

        String name1 = "Java";
        String name2 = "Java";
        System.out.println("name1 == name2: " + (name1 == name2));

        String name3 = new String("Java");
        System.out.println("name1 == name3: " + (name1 == name3));
        System.out.println("name1.equals(name3): " + name1.equals(name3));

        String name4 = "java";
        System.out.println("name1.equals(name4): " + name1.equals(name4));
        System.out.println("name1.equalsIgnoreCase(name4): " + name1.equalsIgnoreCase(name4));

        // ===== APLIKASI PRAKTIS =====
        System.out.println("\n=== APLIKASI PRAKTIS ===");

        int grade = 85, passingGrade = 60, honorRoll = 90;
        System.out.println("Lulus? " + (grade >= passingGrade));
        System.out.println("Honor Roll? " + (grade >= honorRoll));

        int age = 17, drivingAge = 16, votingAge = 18, drinkingAge = 21;
        System.out.println("Boleh mengemudi? " + (age >= drivingAge));
        System.out.println("Boleh memilih? " + (age >= votingAge));
        System.out.println("Boleh minum alkohol? " + (age >= drinkingAge));

        double originalPrice = 100;
        double discountThreshold = 50;
        int customerAge = 65, seniorAge = 60;
        boolean bulkDiscount = originalPrice > discountThreshold;
        boolean seniorDiscount = customerAge >= seniorAge;
        System.out.println("Diskon bulk? " + bulkDiscount);
        System.out.println("Diskon senior? " + seniorDiscount);
        System.out.println("Diskon akhir? " + (bulkDiscount || seniorDiscount));

        // ===== PENGUJIAN BATAS =====
        System.out.println("\n=== PENGUJIAN BATAS ===");

        int score = 100;
        System.out.println("Score dalam rentang 0-100? " + (score >= 0 && score <= 100));

        int[] testScores = {0, 100, -1, 101};
        for (int s : testScores) {
            System.out.println("Score " + s + " valid? " + (s >= 0 && s <= 100));
        }

        int temperature = 25;
        System.out.println("Suhu dalam rentang -10 hingga 40? " + (temperature >= -10 && temperature <= 40));

        int height = 175, minHeight = 160, maxHeight = 200;
        System.out.println("Tinggi dalam rentang? " + (height >= minHeight && height <= maxHeight));

        int testScore = 85;
        if (testScore >= 90) {
            System.out.println("Nilai: A");
        } else if (testScore >= 80) {
            System.out.println("Nilai: B");
        } else if (testScore >= 70) {
            System.out.println("Nilai: C");
        } else if (testScore >= 60) {
            System.out.println("Nilai: D");
        } else {
            System.out.println("Nilai: F");
        }
    }
}

