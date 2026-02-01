
class literals {
    public static void main(String[] args) {

        // Integer literals
        int decimal = 10;
        int binary = 0b1010;
        int octal = 012;
        int hexadecimal = 0xA;

        // Floating-point literals
        float f = 10.5f;      // must end with f
        double d = 20.75;     // default is double
        double scientific = 1.23e3;

        // Character literals
        char ch1 = 'A';
        char ch2 = '9';
        char ch3 = '\u0041'; // Unicode for 'A'

        // String literals
        String s1 = "Hello Java";
        String s2 = "Line1\nLine2";

        // Boolean literals
        boolean isJavaFun = true;
        boolean isEasy = false;

        // Null literal
        String name = null;

        // Printing everything
        System.out.println("Integer literals:");
        System.out.println(decimal);
        System.out.println(binary);
        System.out.println(octal);
        System.out.println(hexadecimal);

        System.out.println("\nFloating-point literals:");
        System.out.println(f);
        System.out.println(d);
        System.out.println(scientific);

        System.out.println("\nCharacter literals:");
        System.out.println(ch1);
        System.out.println(ch2);
        System.out.println(ch3);

        System.out.println("\nString literals:");
        System.out.println(s1);
        System.out.println(s2);

        System.out.println("\nBoolean literals:");
        System.out.println(isJavaFun);
        System.out.println(isEasy);

        System.out.println("\nNull literal:");
        System.out.println(name);
    }
}
