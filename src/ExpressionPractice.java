public class ExpressionPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Expression, Statement & Block
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk memahami
         * perbedaan antara expressions, statements, dan blocks.
         */

        // ===== EXPRESSIONS =====
        System.out.println("=== EXPRESSIONS ===");

        int a = 10;
        int b = 5;

        // Expressions
        int sum = a + b; // arithmetic expression
        int product = a * b; // arithmetic expression
        boolean isAGreater = a > b; // boolean expressiongit
        String greeting = "Hello " + "World"; // string expression
        double power = Math.pow(2, 3); // method call expression

        // Print hasil expression
        System.out.println("Sum (a+b): " + sum);
        System.out.println("Product (a*b): " + product);
        System.out.println("Is a > b? " + isAGreater);
        System.out.println("Greeting: " + greeting);
        System.out.println("2^3 using Math.pow: " + power);

        // ===== STATEMENTS =====
        System.out.println("\n=== STATEMENTS ===");

        // Declaration statement
        int score;

        // Assignment statement
        score = 85;

        // Conditional statement
        if (score >= 60) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }

        // Loop statement
        for (int i = 1; i <= 3; i++) {
            System.out.println("Loop iteration: " + i);
        }

        // ===== BLOCKS =====
        System.out.println("\n=== BLOCKS ===");

        int x = 15;

        // If block
        if (x > 10) {
            String category = "High";
            System.out.println("x: " + x);
            System.out.println("Category: " + category);
        }

        // For loop block
        for (int i = 1; i <= 3; i++) {
            int iteration = i;
            System.out.println("Iteration number: " + iteration);
        }

        // Demonstrasi variable scope
        int outerVariable = 100;

        {
            int innerVariable = 50;
            System.out.println("outerVariable (before modification): " + outerVariable);
            System.out.println("innerVariable: " + innerVariable);

            // Modifikasi outerVariable
            outerVariable += 25;
            System.out.println("outerVariable (after modification in block): " + outerVariable);
        }

        // innerVariable tidak bisa diakses di sini → scope terbatas
        System.out.println("outerVariable (after block): " + outerVariable);
        // System.out.println(innerVariable); // ❌ ERROR: variable tidak dikenal di luar block
    }
}