class If_Else{
    public static void main(String[] args) {
        int num1 = 100;
        int num2 = 200;
        int num3 = 300;
        if (num1==100 && num2==200 && num3==300) {
            System.out.println("All the conditions are true");
            
        } else if (num1==100 || num2==200 || num3==300) {
            System.out.println("At least one condition is true");
        } 
        else {
            System.out.println("condition is false");
        }
    }
}