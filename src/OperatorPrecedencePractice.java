public class OperatorPrecedencePractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operator Precedence
         */

        // ===== PRECEDENCE OPERATOR ARITMATIKA =====
        System.out.println("=== PRECEDENCE OPERATOR ARITMATIKA ===");

        int a = 10, b = 5, c = 2;
        System.out.println("a = " + a + ", b = " + b + ", c = " + c);

        // a + b * c
        System.out.println("Prediksi: a + b * c = 20 (karena b*c dievaluasi dulu)");
        int expr1 = a + b * c;
        System.out.println("Hasil: a + b * c = " + expr1);

        // (a + b) * c
        System.out.println("Prediksi: (a + b) * c = 30 (kurung mengubah urutan)");
        int expr2 = (a + b) * c;
        System.out.println("Hasil: (a + b) * c = " + expr2);

        // a * b + c / 2
        System.out.println("Prediksi: a * b + c / 2 = 51 (a*b dan c/2 dievaluasi lalu dijumlah)");
        int expr3 = a * b + c / 2; // c/2 = 1 (integer division)
        System.out.println("Hasil: a * b + c / 2 = " + expr3);

        // a / b + c * 2
        System.out.println("Prediksi: a / b + c * 2 = 6 (a/b = 2, c*2 = 4)");
        int expr4 = a / b + c * 2;
        System.out.println("Hasil: a / b + c * 2 = " + expr4);

        // ===== PRECEDENCE PERBANDINGAN DAN ARITMATIKA =====
        System.out.println("\n=== PRECEDENCE PERBANDINGAN DAN ARITMATIKA ===");

        int x = 15, y = 10, z = 20;
        System.out.println("x = " + x + ", y = " + y + ", z = " + z);

        // x + y > z - 5
        // Arithmetic di kiri dan kanan dievaluasi dulu lalu dibandingkan
        boolean cmp1 = x + y > z - 5; // 25 > 15 -> true
        System.out.println("x + y > z - 5 -> " + (x + y) + " > " + (z - 5) + " = " + cmp1);

        // x > y + z / 4
        // z/4 dievaluasi dulu, lalu y + (z/4), lalu pembanding
        boolean cmp2 = x > y + z / 4; // 15 > 10 + 5 => 15 > 15 -> false
        System.out.println("x > y + z / 4 -> " + x + " > " + (y + z / 4) + " = " + cmp2);

        // (x + y) > (z - 5) && x < z
        boolean cmp3 = (x + y) > (z - 5) && x < z;
        System.out.println("(x + y) > (z - 5) && x < z = " + cmp3);

        // x * 2 + y > z && y < x + 5
        // langkah: hitung x*2+y lalu bandingkan dengan z, lalu cek kondisi kanan
        boolean cmp4 = x * 2 + y > z && y < x + 5;
        System.out.println("x * 2 + y > z && y < x + 5 -> " + cmp4);

        // ===== PRECEDENCE OPERATOR LOGIKA =====
        System.out.println("\n=== PRECEDENCE OPERATOR LOGIKA ===");

        boolean p = true, q = false, r = true;
        System.out.println("p = " + p + ", q = " + q + ", r = " + r);

        // p && q || r
        // && memiliki precedence lebih tinggi, jadi (p && q) || r
        boolean logic1 = p && q || r;
        System.out.println("p && q || r = (p && q) || r = " + logic1);

        // p || q && r
        // ekuivalen dengan p || (q && r)
        boolean logic2 = p || q && r;
        System.out.println("p || q && r = p || (q && r) = " + logic2);

        // !p && q || r
        // ! memiliki precedence tertinggi -> (!p) && q || r
        boolean logic3 = !p && q || r;
        System.out.println("!p && q || r = (!p && q) || r = " + logic3);

        // p && (q || r)
        boolean logic4 = p && (q || r);
        System.out.println("p && (q || r) = " + logic4);

        // ===== TIPE OPERATOR CAMPURAN =====
        System.out.println("\n=== TIPE OPERATOR CAMPURAN ===");

        int num1 = 25, num2 = 15, num3 = 30;
        System.out.println("num1 = " + num1 + ", num2 = " + num2 + ", num3 = " + num3);

        // num1 > num2 + 5 && num3 / 2 < num1
        // urutan: num2+5, num3/2, kemudian banding dan &&
//      num2+5 = 20 -> 25 > 20 true
//      num3/2 = 15 -> 15 < 25 true
        boolean mixed1 = num1 > num2 + 5 && num3 / 2 < num1;
        System.out.println("num1 > num2 + 5 && num3 / 2 < num1 = " + mixed1);

        // num1 + num2 > 30 || num3 - num1 < 10 && num2 > 10
        // precedence: && dievaluasi sebelum ||
        boolean mixed2 = num1 + num2 > 30 || num3 - num1 < 10 && num2 > 10;
        System.out.println("num1 + num2 > 30 || num3 - num1 < 10 && num2 > 10 = " + mixed2);

        // (num1 + num2 > 30 || num3 - num1 < 10) && num2 > 10
        boolean mixed3 = (num1 + num2 > 30 || num3 - num1 < 10) && num2 > 10;
        System.out.println("(num1 + num2 > 30 || num3 - num1 < 10) && num2 > 10 = " + mixed3);

        // ===== UNARY OPERATORS DAN PRECEDENCE =====
        System.out.println("\n=== UNARY OPERATORS DAN PRECEDENCE ===");

        int value = 8;
        System.out.println("value awal = " + value);

        // ++value * 2 : ++value terjadi dulu, lalu dikalikan
        int r1 = ++value * 2; // value -> 9, r1 = 18
        System.out.println("++value * 2 => hasil = " + r1 + ", value sekarang = " + value);

        // reset
        value = 8;
        int r2 = value++ * 2; // r2 = 8*2 = 16, lalu value -> 9
        System.out.println("value++ * 2 => hasil = " + r2 + ", value sekarang = " + value);

        // reset
        value = 8;
        int r3 = 2 * ++value; // ++value -> 9, r3 = 18
        System.out.println("2 * ++value => hasil = " + r3 + ", value sekarang = " + value);

        // reset
        value = 8;
        int r4 = -value + 10; // unary minus dulu -> -8 + 10 = 2
        System.out.println("-value + 10 => hasil = " + r4);

        // ===== PRECEDENCE OPERATOR ASSIGNMENT =====
        System.out.println("\n=== PRECEDENCE OPERATOR ASSIGNMENT ===");

        a = 5;
        b = 10;
        System.out.println("a = " + a + ", b = " + b);

        // a += b * 2 -> aritmatika (b*2) dievaluasi dahulu
        a += b * 2; // a = 5 + (10*2) = 25
        System.out.println("Setelah a += b * 2 -> a = " + a);

        // reset a
        a = 5;
        a *= b + 3; // a = 5 * (10 + 3) = 65
        System.out.println("Setelah a *= b + 3 -> a = " + a);

        // ternary assignment
        a = b > 5 ? b * 2 : b / 2; // b = 10 => a = 20
        System.out.println("a = b > 5 ? b * 2 : b / 2 -> a = " + a);

        // ===== TANDA KURUNG DAN OVERRIDE PRECEDENCE =====
        System.out.println("\n=== TANDA KURUNG DAN OVERRIDE PRECEDENCE ===");

        a = 8; b = 4; c = 2; int d = 6;
        System.out.println("a = " + a + ", b = " + b + ", c = " + c + ", d = " + d);

        // a + b * c - d
        // b*c = 8 -> a + 8 = 16 -> 16 - d = 10
        int t1 = a + b * c - d;
        System.out.println("a + b * c - d = " + t1 + " (langkah: b*c=8; a+8=16; 16-d=10)");

        // (a + b) * (c - d)
        // (a+b)=12; (c-d)=-4; 12 * -4 = -48
        int t2 = (a + b) * (c - d);
        System.out.println("(a + b) * (c - d) = " + t2 + " (langkah: (a+b)=12; (c-d)=-4; 12*-4=-48)");

        // a > b && c < d || a == b  vs a > b && (c < d || a == b)
        boolean leftLogical = a > b && c < d || a == b;
        boolean rightLogical = a > b && (c < d || a == b);
        System.out.println("a > b && c < d || a == b = " + leftLogical);
        System.out.println("a > b && (c < d || a == b) = " + rightLogical);

        // nested complex
        // ((a + b) * c) / (d - 2) > (a - b)
        int leftNum = ((a + b) * c) / (d - 2); // ((8+4)*2)/(6-2) = (12*2)/4 = 24/4 = 6
        int rightNum = (a - b); // 8-4 = 4
        boolean nested = leftNum > rightNum; // 6 > 4 => true
        System.out.println("((a + b) * c) / (d - 2) = " + leftNum + ", (a - b) = " + rightNum + ", > ? " + nested);
    }
}

