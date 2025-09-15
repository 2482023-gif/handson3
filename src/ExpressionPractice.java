public class ExpressionPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Expression, Statement & Block
         */

        // ===== EXPRESSIONS =====
        System.out.println("=== EXPRESSIONS ===");

        int a = 10;
        int b = 5;

        // Latihan 1
        int sum = a + b; // arithmetic expression
        int product = a * b; // arithmetic expression
        boolean isAGreater = a > b; // boolean expression
        String greeting = "Hello" + " " + "World"; // string expression
        double powerResult = Math.pow(2, 3); // method call expression

        System.out.println("Sum (a + b): " + sum);
        System.out.println("Product (a * b): " + product);
        System.out.println("Is a > b? " + isAGreater);
        System.out.println("Greeting: " + greeting);
        System.out.println("Math.pow(2,3): " + powerResult);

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
            System.out.println("x = " + x + ", category = " + category);
        }

        // For loop block
        for (int i = 1; i <= 3; i++) {
            int iteration = i;
            System.out.println("Iteration inside block: " + iteration);
        }

        // Demonstrasi variable scope
        int outerVariable = 100;

        {
            int innerVariable = 50;
            System.out.println("Outer before modification = " + outerVariable);
            System.out.println("Inner = " + innerVariable);

            // Modify outerVariable inside block
            outerVariable += 25;
            System.out.println("Outer after modification = " + outerVariable);
        }

        System.out.println("OuterVariable after block = " + outerVariable);

        // Baris berikut akan error karena innerVariable hanya hidup di dalam block
        // System.out.println(innerVariable);
    }
}
