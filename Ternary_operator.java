public class Ternary_operator{
    public static void main(String[] args) {
        int num1 = 100;
        int num2 = 200;
        int num3 = 300;
        String result = (num1==100 && num2==200 && num3==300) ? "All the conditions are true" : "condition is false";
        System.out.println(result);
    }
}