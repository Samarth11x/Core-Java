public class JavaBasics {
    public static void main(String[] args) {
        // 1) Declare, initialize, assign
        int x;          // declaration
        x = 5;          // assignment
        int y = 10;     // declaration + initialization
        System.out.println("x=" + x + ", y=" + y);

        // 2) Primitive types and reference types
        double d = 3.14;         // double literal
        boolean flag = true;     // boolean literal
        char ch = 'A';           // char literal
        String str = "Hello";   // string literal
        System.out.println("d=" + d + ", flag=" + flag + ", ch=" + ch + ", str=" + str);

        // 3) Type casting
        // Widening (automatic): int -> double
        double sum = x + y + d; // int promoted to double
        // Narrowing (explicit): double -> int
        int dd = (int) d; // fractional part lost
        System.out.println("sum=" + sum + ", (int)d=" + dd);

        // Casting example that overflows (shows data loss)
        int big = 130;
        byte small = (byte) big; // 130 -> -126 due to overflow
        System.out.println("big=" + big + ", small=" + small);

        // 4) Constants (final) and literals
        final double PI = 3.1415926535; // constant
        // PI = 3.0; // compile error if uncommented

        int hex = 0xFF;         // hex literal (255)
        int bin = 0b1010;       // binary literal (10)
        long million = 1_000_000L; // long literal with underscore for readability
        float f = 1.5f;         // float literal needs 'f'
        System.out.println("PI=" + PI + ", hex=" + hex + ", bin=" + bin + ", million=" + million + ", f=" + f);

        // 5) Char literals and escape sequences
        char newLine = '\n';
        char tab = '\t';
        char unicodeOmega = '\u03A9'; // Unicode omega
        System.out.print("Chars: tab->[" + tab + "] newline->[" + newLine + "] omega->[" + unicodeOmega + "]\n");

        // 6) String literals and concatenation
        String hello = "Hello" + ", world!";
        String mixed = "x + y = " + (x + y); // parentheses ensure arithmetic before concatenation
        System.out.println(hello);
        System.out.println(mixed);

        // 7) Null literal and empty string
        String empty = "";    // empty string
        String none = null;     // null reference
        System.out.println("empty length=" + empty.length() + ", none==null? " + (none == null));

        // 8) Boxing / Unboxing (wrapper types)
        Integer boxed = Integer.valueOf(42); // boxing
        int unboxed = boxed;                  // unboxing (auto)
        System.out.println("boxed=" + boxed + ", unboxed=" + unboxed);

        // 9) Useful notes: string vs char
        // A char holds a single character in single quotes; a String is in double quotes.
        // Examples:
        char single = 'Z';
        String multiple = "Z"; // still a String
        System.out.println("char: " + single + ", String: " + multiple);
    }
}
