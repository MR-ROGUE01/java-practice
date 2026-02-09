class Logical_Operator{
    public static void main(String[] args) {
        int num1 = 100;
        int num2 = 200;
        boolean result = num1 > num2 || num1 < num2;
        boolean result1 = num1 > num2 && num1 < num2;
        boolean result2 = num1 == num2 || num1 != num2;
        boolean result3 = num1 == num2 && num1 != num2;
        System.out.println(result);
        System.out.println(result1);
        System.out.println(result2);
        System.out.println(result3);

        
    }
} 