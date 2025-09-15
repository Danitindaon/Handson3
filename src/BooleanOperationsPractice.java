public class BooleanOperationsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operasi Boolean
         */

        // ===== OPERATOR BOOLEAN DASAR =====
        System.out.println("=== OPERATOR BOOLEAN DASAR ===");

        // Latihan 1: AND (&&)
        boolean isLoggedIn = true;
        boolean hasPermission = false;
        boolean canAccessAdmin = isLoggedIn && hasPermission;
        System.out.println("Akses admin: " + canAccessAdmin);

        System.out.println("true && true   = " + (true && true));
        System.out.println("true && false  = " + (true && false));
        System.out.println("false && true  = " + (false && true));
        System.out.println("false && false = " + (false && false));

        // Latihan 2: OR (||)
        boolean isWeekend = false;
        boolean isHoliday = true;
        boolean isDayOff = isWeekend || isHoliday;
        System.out.println("\nHari libur: " + isDayOff);

        System.out.println("true || true   = " + (true || true));
        System.out.println("true || false  = " + (true || false));
        System.out.println("false || true  = " + (false || true));
        System.out.println("false || false = " + (false || false));

        // Latihan 3: NOT (!)
        boolean isRaining = true;
        boolean isSunny = !isRaining;
        System.out.println("\nIs Raining: " + isRaining);
        System.out.println("Is Sunny (NOT): " + isSunny);
        System.out.println("Double NOT (!!isRaining): " + (!!isRaining));
        System.out.println("!(5 > 3) = " + !(5 > 3) + " (karena 5>3 = true, lalu NOT jadi false)");

        // ===== EKSPRESI BOOLEAN GABUNGAN =====
        System.out.println("\n=== EKSPRESI BOOLEAN GABUNGAN ===");

        boolean attendanceGood = true;
        boolean gradesHigh = false;
        boolean behaviorGood = true;

        boolean outstanding = attendanceGood && gradesHigh && behaviorGood;
        boolean satisfactory = attendanceGood && (gradesHigh || behaviorGood);
        boolean needsImprovement = !attendanceGood || !behaviorGood;

        System.out.println("Outstanding: " + outstanding);
        System.out.println("Memuaskan : " + satisfactory);
        System.out.println("Perlu perbaikan: " + needsImprovement);

        // ===== APLIKASI PRAKTIS =====
        System.out.println("\n=== APLIKASI PRAKTIS ===");

        boolean hasKeyCard = true;
        boolean knowsPassword = false;
        boolean isAuthorizedTime = true;
        boolean isEmergency = false;

        boolean normalAccess = hasKeyCard && knowsPassword && isAuthorizedTime;
        boolean emergencyAccess = isEmergency || (hasKeyCard && isAuthorizedTime);
        boolean deniedAccess = !(normalAccess || emergencyAccess);

        System.out.println("Normal Access   : " + normalAccess);
        System.out.println("Emergency Access: " + emergencyAccess);
        System.out.println("Denied Access   : " + deniedAccess);

        boolean isSnowing = true;
        int temperature = -5;
        boolean isCloudy = true;
        isRaining = false; // update untuk latihan ini

        boolean goodWeather = !isRaining && !isSnowing && temperature > 0;
        boolean needUmbrella = isRaining || (isCloudy && temperature > 20);
        boolean roadDangerous = isSnowing || (isRaining && temperature < 5);

        System.out.println("\nCuaca bagus untuk outdoor: " + goodWeather);
        System.out.println("Butuh payung: " + needUmbrella);
        System.out.println("Jalan berbahaya: " + roadDangerous);

        // ===== EVALUASI SHORT-CIRCUIT =====
        System.out.println("\n=== EVALUASI SHORT-CIRCUIT ===");

        int a = 5, b = 0;

        // Tidak error division by zero, karena (b != 0) false duluan -> RHS tidak dievaluasi
        boolean test1 = (b != 0) && (a / b > 2);
        System.out.println("(b != 0) && (a / b > 2) = " + test1);

        // Tidak error juga, karena (b == 0) true -> RHS tidak dievaluasi
        boolean test2 = (b == 0) || (a / b > 2);
        System.out.println("(b == 0) || (a / b > 2) = " + test2);

        // Latihan 8: simulasi
        boolean expensiveCheck1 = false;
        boolean expensiveCheck2 = true;

        // AND: karena expensiveCheck1 = false, maka RHS (expensiveCheck2) tidak dievaluasi
        boolean resultAnd = expensiveCheck1 && expensiveCheck2;
        System.out.println("expensiveCheck1 && expensiveCheck2 = " + resultAnd +
                " (expensiveCheck2 tidak dipanggil karena short-circuit)");

        // OR: karena expensiveCheck2 = true, maka RHS (expensiveCheck1) tidak dievaluasi
        boolean resultOr = expensiveCheck2 || expensiveCheck1;
        System.out.println("expensiveCheck2 || expensiveCheck1 = " + resultOr +
                " (expensiveCheck1 tidak dipanggil karena short-circuit)");
    }
}