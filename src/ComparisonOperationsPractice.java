public class ComparisonOperationsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operasi Perbandingan
         */

        // ===== PERBANDINGAN NUMERIK DASAR =====
        System.out.println("=== PERBANDINGAN NUMERIK DASAR ===");

        int firstNum = 25, secondNum = 18;
        System.out.println("25 > 18  = " + (firstNum > secondNum));
        System.out.println("25 < 18  = " + (firstNum < secondNum));
        System.out.println("25 >= 18 = " + (firstNum >= secondNum));
        System.out.println("25 <= 18 = " + (firstNum <= secondNum));
        System.out.println("25 == 18 = " + (firstNum == secondNum));
        System.out.println("25 != 18 = " + (firstNum != secondNum));

        // ===== PERBANDINGAN FLOATING-POINT =====
        System.out.println("\n=== PERBANDINGAN FLOATING-POINT ===");

        double price1 = 19.99, price2 = 20.0;
        System.out.println("Harga lebih murah? price1 < price2 = " + (price1 < price2));
        System.out.println("Selisih harga < 1.0 = " + (Math.abs(price1 - price2) < 1.0));

        double trickySum = 0.1 + 0.2;
        System.out.println("0.1 + 0.2 = " + trickySum);
        System.out.println("0.1 + 0.2 == 0.3 ? " + (trickySum == 0.3) +
                " (false karena presisi floating-point)");

        // ===== PERBANDINGAN KARAKTER =====
        System.out.println("\n=== PERBANDINGAN KARAKTER ===");

        char letter1 = 'A', letter2 = 'B';
        System.out.println("'A' < 'B' = " + (letter1 < letter2) +
                " (karena ASCII 'A'=65, 'B'=66)");
        System.out.println("'a' < 'B' = " + ('a' < 'B') +
                " (karena ASCII 'a'=97 lebih besar dari 'B'=66)");
        char digit = '5';
        System.out.println("'5' antara '0' dan '9'? " + (digit >= '0' && digit <= '9'));

        // ===== PERBANDINGAN STRING =====
        System.out.println("\n=== PERBANDINGAN STRING ===");

        String name1 = "Java";
        String name2 = "Java";
        System.out.println("name1 == name2 ? " + (name1 == name2) + " (true karena referensi sama di string pool)");

        String name3 = new String("Java");
        System.out.println("name1 == name3 ? " + (name1 == name3) + " (false karena objek berbeda)");
        System.out.println("name1.equals(name3) ? " + name1.equals(name3) + " (true karena isi sama)");
        System.out.println("equals case-sensitive: " + "Java".equals("java"));
        System.out.println("equalsIgnoreCase: " + "Java".equalsIgnoreCase("java"));

        // ===== APLIKASI PRAKTIS =====
        System.out.println("\n=== APLIKASI PRAKTIS ===");

        int grade = 85, passingGrade = 60, honorRoll = 90;
        System.out.println("Lulus? " + (grade >= passingGrade));
        System.out.println("Honor roll? " + (grade >= honorRoll));

        int age = 17, drivingAge = 16, votingAge = 18, drinkingAge = 21;
        System.out.println("Boleh mengemudi? " + (age >= drivingAge));
        System.out.println("Boleh memilih? " + (age >= votingAge));
        System.out.println("Boleh minum alkohol? " + (age >= drinkingAge));

        int originalPrice = 100, discountThreshold = 50;
        int customerAge = 65, seniorAge = 60;
        boolean bulkDiscount = originalPrice > discountThreshold;
        boolean seniorDiscount = customerAge >= seniorAge;
        boolean eligibleDiscount = bulkDiscount || seniorDiscount;
        System.out.println("Diskon bulk? " + bulkDiscount);
        System.out.println("Diskon senior? " + seniorDiscount);
        System.out.println("Kelayakan diskon akhir: " + eligibleDiscount);

        // ===== PENGUJIAN BATAS =====
        System.out.println("\n=== PENGUJIAN BATAS ===");

        int score = 100;
        System.out.println("Score dalam 0-100? " + (score >= 0 && score <= 100));

        int[] testScores = {0, 100, -1, 101};
        for (int s : testScores) {
            System.out.println("Score " + s + " valid? " + (s >= 0 && s <= 100));
        }

        int temperature = -15;
        System.out.println("Suhu " + temperature + " valid? " + (temperature >= -10 && temperature <= 40));

        // Latihan 8
        int height = 175, minHeight = 160, maxHeight = 200;
        System.out.println("Tinggi 175 valid? " + (height >= minHeight && height <= maxHeight));

        score = 85; // uji sistem grading
        if (score >= 90) {
            System.out.println("Nilai A");
        } else if (score >= 80) {
            System.out.println("Nilai B");
        } else if (score >= 70) {
            System.out.println("Nilai C");
        } else if (score >= 60) {
            System.out.println("Nilai D");
        } else {
            System.out.println("Nilai F");
        }
    }
}