public class BooleanOperationsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operasi Boolean
         */

        // ===== OPERATOR BOOLEAN DASAR =====
        System.out.println("=== OPERATOR BOOLEAN DASAR ===");

        // Latihan 1: Operator AND (&&)
        boolean isLoggedIn = true, hasPermission = false;
        System.out.println("Akses admin panel? " + (isLoggedIn && hasPermission));

        // Test keempat kombinasi operator AND
        System.out.println("true && true: " + (true && true));
        System.out.println("true && false: " + (true && false));
        System.out.println("false && true: " + (false && true));
        System.out.println("false && false: " + (false && false));

        // Latihan 2: Operator OR (||)
        boolean isWeekend = false, isHoliday = true;
        System.out.println("Hari libur? " + (isWeekend || isHoliday));

        // Test keempat kombinasi operator OR
        System.out.println("true || true: " + (true || true));
        System.out.println("true || false: " + (true || false));
        System.out.println("false || true: " + (false || true));
        System.out.println("false || false: " + (false || false));

        // Latihan 3: Operator NOT (!)
        boolean isRaining = true;
        boolean isSunny = !isRaining;
        System.out.println("Sedang hujan? " + isRaining);
        System.out.println("Sedang cerah? " + isSunny);

        System.out.println("!(!isRaining): " + (!(!isRaining)));
        System.out.println("!(5 > 3): " + (!(5 > 3)));

        // ===== EKSPRESI BOOLEAN GABUNGAN =====
        System.out.println("\n=== EKSPRESI BOOLEAN GABUNGAN ===");

        boolean attendanceGood = true, gradesHigh = false, behaviorGood = true;

        boolean isOutstanding = attendanceGood && gradesHigh && behaviorGood;
        boolean isSatisfactory = attendanceGood && (gradesHigh || behaviorGood);
        boolean needsImprovement = !attendanceGood || !behaviorGood;

        System.out.println("Siswa outstanding? " + isOutstanding);
        System.out.println("Siswa memuaskan? " + isSatisfactory);
        System.out.println("Perlu perbaikan? " + needsImprovement);

        // ===== APLIKASI PRAKTIS =====
        System.out.println("\n=== APLIKASI PRAKTIS ===");

        // Latihan 5: Sistem kontrol akses
        boolean hasKeyCard = true, knowsPassword = false, isAuthorizedTime = true, isEmergency = false;

        boolean normalAccess = hasKeyCard && knowsPassword && isAuthorizedTime;
        boolean emergencyAccess = isEmergency || (hasKeyCard && isAuthorizedTime);
        boolean deniedAccess = !(normalAccess || emergencyAccess);

        System.out.println("Akses normal? " + normalAccess);
        System.out.println("Akses darurat? " + emergencyAccess);
        System.out.println("Akses ditolak? " + deniedAccess);

        // Latihan 6: Pengambilan keputusan berdasarkan cuaca
        isRaining = false;
        boolean isSnowing = true;
        int temperature = -5;
        boolean isCloudy = true;

        boolean goodWeather = !isRaining && !isSnowing && temperature > 0;
        boolean needUmbrella = isRaining || (isCloudy && temperature > 20);
        boolean dangerousRoads = isSnowing || (isRaining && temperature < 5);

        System.out.println("Cuaca bagus untuk outdoor? " + goodWeather);
        System.out.println("Perlu payung? " + needUmbrella);
        System.out.println("Jalan berbahaya? " + dangerousRoads);

        // ===== EVALUASI SHORT-CIRCUIT =====
        System.out.println("\n=== EVALUASI SHORT-CIRCUIT ===");

        // Latihan 7: Short-circuit AND & OR
        int a = 5, b = 0;

        boolean test1 = (b != 0) && (a / b > 2);
        System.out.println("(b != 0) && (a / b > 2): " + test1);

        boolean test2 = (b == 0) || (a / b > 2);
        System.out.println("(b == 0) || (a / b > 2): " + test2);

        // Komentar:
        // Pada test1, (b != 0) = false, maka ekspresi berhenti di kiri (short-circuit), tidak terjadi pembagian nol.
        // Pada test2, (b == 0) = true, maka ekspresi berhenti di kiri, tidak terjadi pembagian nol.

        // Latihan 8: Short-circuit dengan simulasi method
        boolean expensiveCheck1 = false, expensiveCheck2 = true;

        // Jika ini method: expensiveCheck1 && expensiveCheck2
        // Karena yang kiri false, maka kanan tidak akan dievaluasi.
        System.out.println("expensiveCheck1 && expensiveCheck2: " + (expensiveCheck1 && expensiveCheck2));

        // Jika ini method: expensiveCheck2 || expensiveCheck1
        // Karena yang kiri true, maka kanan tidak akan dievaluasi.
        System.out.println("expensiveCheck2 || expensiveCheck1: " + (expensiveCheck2 || expensiveCheck1));
    }
}
