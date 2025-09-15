public class UnaryOperatorsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Unary Operators
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk memahami
         * unary operators, terutama perbedaan antara pre dan post increment/decrement.
         */

        // ===== OPERATOR INCREMENT DAN DECREMENT =====
        System.out.println("=== OPERATOR INCREMENT DAN DECREMENT ===");

        // Latihan 1
        int counter = 5;

        System.out.println("Pre-increment (++counter): " + (++counter)); // counter jadi 6
        System.out.println("Post-increment (counter++): " + (counter++)); // tampil 6, counter jadi 7
        counter = 5;
        System.out.println("Pre-decrement (--counter): " + (--counter)); // counter jadi 4
        System.out.println("Post-decrement (counter--): " + (counter--)); // tampil 4, counter jadi 3

        // ===== PERILAKU PRE vs POST INCREMENT =====
        System.out.println("\n=== PERILAKU PRE vs POST INCREMENT ===");

        int a = 10, b = 10;
        int result1 = ++a; // a jadi 11 dulu, baru assign
        System.out.println("a = " + a + ", result1 = " + result1);

        int result2 = b++; // assign dulu 10, baru b jadi 11
        System.out.println("b = " + b + ", result2 = " + result2);

        // ===== PERILAKU PRE vs POST DECREMENT =====
        System.out.println("\n=== PERILAKU PRE vs POST DECREMENT ===");

        int x = 8, y = 8;
        System.out.println("Pre-decrement (--x): " + (--x)); // x jadi 7
        System.out.println("x sekarang: " + x);
        System.out.println("Post-decrement (y--): " + (y--)); // tampil 8, y jadi 7
        System.out.println("y sekarang: " + y);

        // ===== UNARY PLUS DAN MINUS =====
        System.out.println("\n=== UNARY PLUS DAN MINUS ===");

        int positive = 42;
        int negative = -positive;
        int backToPositive = -negative;
        int sameValue = +positive;

        System.out.println("positive = " + positive);
        System.out.println("negative = " + negative);
        System.out.println("backToPositive = " + backToPositive);
        System.out.println("sameValue = " + sameValue);

        // ===== OPERATOR BOOLEAN NOT =====
        System.out.println("\n=== OPERATOR BOOLEAN NOT ===");

        boolean isReady = true;
        boolean isNotReady = !isReady;

        System.out.println("isReady = " + isReady);
        System.out.println("isNotReady = " + isNotReady);

        int num = 5;
        System.out.println(num + " != 0 ? " + (num != 0));

        boolean doubleNot = !!isReady;
        System.out.println("!!isReady = " + doubleNot);

        // ===== APLIKASI PRAKTIS =====
        System.out.println("\n=== APLIKASI PRAKTIS ===");

        int attempts = 0;
        attempts++;
        System.out.println("Attempt: " + attempts);
        attempts++;
        System.out.println("Attempt: " + attempts);
        attempts++;
        System.out.println("Attempt: " + attempts);

        int lives = 3;
        lives--;
        System.out.println("Lives remaining: " + lives);
        lives--;
        System.out.println("Lives remaining: " + lives);
        lives--;
        System.out.println("Lives remaining: " + lives);

        int i = 1;
        while (i <= 5) {
            System.out.println("Loop counter: " + i++);
        }

        int countdown = 3;
        while (countdown > 0) {
            System.out.println("Countdown: " + countdown--);
        }

        // ===== SKENARIO MENANTANG =====
        System.out.println("\n=== SKENARIO MENANTANG ===");

        int value = 5;
        int hasil1 = value++ + ++value; // prediksi: (5) + (7) = 12
        System.out.println("hasil1 = " + hasil1 + ", value akhir = " + value);

        value = 5;
        int hasil2 = --value + value--; // prediksi: (4) + (4) = 8
        System.out.println("hasil2 = " + hasil2 + ", value akhir = " + value);

        int score = 10;
        System.out.println("Math.max(++score, 12) = " + Math.max(++score, 12));
        System.out.println("score setelah ++score: " + score);

        score = 10;
        System.out.println("Math.max(score++, 12) = " + Math.max(score++, 12));
        System.out.println("score setelah score++: " + score);
    }
}