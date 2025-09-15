public class OperatorPrecedencePractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operator Precedence
         */

        // ===== PRECEDENCE OPERATOR ARITMATIKA =====
        System.out.println("=== PRECEDENCE OPERATOR ARITMATIKA ===");

        int a = 10, b = 5, c = 2;

        // a + b * c
        // Prediksi: b*c = 5*2 = 10; a + 10 = 20
        int result1 = a + b * c;
        System.out.println("a + b * c -> Prediksi = 20, Hasil = " + result1);

        // (a + b) * c
        // Prediksi: (10+5)=15; 15*2 = 30
        int result2 = (a + b) * c;
        System.out.println("(a + b) * c -> Prediksi = 30, Hasil = " + result2);

        // a * b + c / 2
        // Urutan: a*b then c/2 (integer), then addition
        // a*b = 10*5 = 50; c/2 = 2/2 = 1; => 50 + 1 = 51
        int result3 = a * b + c / 2;
        System.out.println("a * b + c / 2 -> Hasil = " + result3 + " (a*b + (c/2))");

        // a / b + c * 2
        // Step: a/b (integer) = 10/5 = 2; c*2 = 4; => 2 + 4 = 6
        int result4 = a / b + c * 2;
        System.out.println("a / b + c * 2 -> Hasil = " + result4 + " ( (a/b) + (c*2) )");

        // ===== PRECEDENCE PERBANDINGAN DAN ARITMATIKA =====
        System.out.println("\n=== PRECEDENCE PERBANDINGAN DAN ARITMATIKA ===");

        int x = 15, y = 10, z = 20;

        // x + y > z - 5
        // langkah: x+y = 25; z-5 = 15; 25 > 15 -> true
        boolean ex1 = x + y > z - 5;
        System.out.println("x + y > z - 5 -> " + ex1 + "  (25 > 15)");

        // x > y + z / 4
        // langkah: z/4 = 5; y + 5 = 15; x > 15 -> 15 > 15 => false
        boolean ex2 = x > y + z / 4;
        System.out.println("x > y + z/4 -> " + ex2 + "  (15 > (10 + (20/4))? false)");

        // (x + y) > (z - 5) && x < z
        // tanda kurung memaksa bagian kiri & kanan perbandingan dievaluasi dulu
        boolean ex3 = (x + y) > (z - 5) && x < z;
        System.out.println("(x+y) > (z-5) && x < z -> " + ex3);

        // x * 2 + y > z && y < x + 5
        // langkah: x*2 = 30; + y = 40; 40 > 20 -> true; y < x+5 -> 10 < 20 true => true && true = true
        boolean ex4 = x * 2 + y > z && y < x + 5;
        System.out.println("x * 2 + y > z && y < x + 5 -> " + ex4);

        // ===== PRECEDENCE OPERATOR LOGIKA =====
        System.out.println("\n=== PRECEDENCE OPERATOR LOGIKA ===");

        boolean p = true, q = false, r = true;

        // p && q || r
        // && dievaluasi sebelum || -> (p && q) = false -> false || r = true
        boolean l1 = p && q || r;
        System.out.println("p && q || r -> " + l1 + "  ((p&&q) || r)");

        // p || q && r
        // q&&r dievaluasi dulu -> false -> p || false = true
        boolean l2 = p || q && r;
        System.out.println("p || q && r -> " + l2 + "  (p || (q&&r))");

        // !p && q || r
        // !p dievaluasi paling dulu -> !true = false -> false && q = false -> false || r = true
        boolean l3 = !p && q || r;
        System.out.println("!p && q || r -> " + l3 + "  ((!p && q) || r)");

        // p && (q || r)  vs  p && q || r
        boolean l4a = p && (q || r);
        boolean l4b = p && q || r; // sama dengan (p && q) || r
        System.out.println("p && (q || r) -> " + l4a);
        System.out.println("p && q || r -> " + l4b);

        // ===== TIPE OPERATOR CAMPURAN =====
        System.out.println("\n=== TIPE OPERATOR CAMPURAN ===");

        int num1 = 25, num2 = 15, num3 = 30;

        // num1 > num2 + 5 && num3 / 2 < num1
        // urutan: num2+5, num3/2 (integer), lalu perbandingan, lalu &&
        boolean mix1 = num1 > num2 + 5 && num3 / 2 < num1;
        System.out.println("num1 > num2 + 5 && num3/2 < num1 -> " + mix1);

        // num1 + num2 > 30 || num3 - num1 < 10 && num2 > 10
        // operator perbandingan dievaluasi dulu, && lebih tinggi dari ||
        // jadi: left = (num1+num2 > 30) -> true
        // right = (num3 - num1 < 10) && (num2 > 10) -> true && true = true
        // akhirnya true || true = true
        boolean mix2 = num1 + num2 > 30 || num3 - num1 < 10 && num2 > 10;
        System.out.println("num1 + num2 > 30 || num3 - num1 < 10 && num2 > 10 -> " + mix2);

        // dengan tanda kurung: (num1 + num2 > 30 || num3 - num1 < 10) && num2 > 10
        // bagian dalam () dievaluasi dulu, lalu hasil && num2>10
        boolean mix3 = (num1 + num2 > 30 || num3 - num1 < 10) && num2 > 10;
        System.out.println("(num1 + num2 > 30 || num3 - num1 < 10) && num2 > 10 -> " + mix3);

        // ===== UNARY OPERATORS DAN PRECEDENCE =====
        System.out.println("\n=== UNARY OPERATORS DAN PRECEDENCE ===");

        int value;

        value = 8;
        // ++value * 2 -> prefix: value becomes 9, lalu 9*2 = 18
        int u1 = ++value * 2;
        System.out.println("++value * 2 -> hasil = " + u1 + " (value sekarang = " + value + ")");

        value = 8;
        // value++ * 2 -> postfix: gunakan value 8 dahulu -> 8*2 = 16, lalu value menjadi 9
        int u2 = value++ * 2;
        System.out.println("value++ * 2 -> hasil = " + u2 + " (value setelah ekspresi = " + value + ")");

        value = 8;
        // 2 * ++value -> prefix: value=9, lalu 2*9 = 18
        int u3 = 2 * ++value;
        System.out.println("2 * ++value -> hasil = " + u3 + " (value sekarang = " + value + ")");

        value = 8;
        // -value + 10 -> unary minus bekerja dulu: -8 + 10 = 2
        int u4 = -value + 10;
        System.out.println("-value + 10 -> hasil = " + u4);

        // ===== PRECEDENCE OPERATOR ASSIGNMENT =====
        System.out.println("\n=== PRECEDENCE OPERATOR ASSIGNMENT ===");

        a = 5;
        b = 10;
        // a += b * 2 -> b*2 dihitung dulu (20), lalu a = a + 20 -> 25
        a += b * 2;
        System.out.println("a += b * 2 -> a = " + a);

        a = 5; // reset
        // a *= b + 3 -> b+3 dihitung dulu (13), lalu a = a * 13 -> 65
        a *= b + 3;
        System.out.println("a *= b + 3 -> a = " + a);

        // ternary dengan assignment
        a = (b > 5) ? b * 2 : b / 2;
        // b=10 -> b>5 true -> a = 20
        System.out.println("a = b > 5 ? b*2 : b/2 -> a = " + a);

        // ===== TANDA KURUNG DAN OVERRIDE PRECEDENCE =====
        System.out.println("\n=== TANDA KURUNG DAN OVERRIDE PRECEDENCE ===");

        a = 8; b = 4; c = 2; int d = 6;

        // a + b * c - d  vs (a + b) * (c - d)
        // a + b * c - d -> 8 + (4*2) - 6 = 8 + 8 - 6 = 10
        int exA = a + b * c - d;
        // (a + b) * (c - d) -> (8+4) * (2-6) = 12 * (-4) = -48
        int exB = (a + b) * (c - d);
        System.out.println("a + b * c - d -> " + exA);
        System.out.println("(a + b) * (c - d) -> " + exB);

        // a > b && c < d || a == b  vs  a > b && (c < d || a == b)
        boolean exC = a > b && c < d || a == b; // ((a>b) && (c<d)) || (a==b)
        boolean exD = a > b && (c < d || a == b); // (a>b) && ((c<d) || (a==b))
        System.out.println("a > b && c < d || a == b -> " + exC);
        System.out.println("a > b && (c < d || a == b) -> " + exD);

        // Nested complex example:
        // ((a + b) * c) / (d - 2) > (a - b)
        // langkah: (a+b)=12 -> *c =24 -> (d-2)=4 -> 24/4 = 6 -> (a-b)=4 -> 6 > 4 => true
        boolean nested = ((a + b) * c) / (d - 2) > (a - b);
        System.out.println("((a + b) * c) / (d - 2) > (a - b) -> " + nested);
    }
}