public class OperatorDemo{
    public static void main(String[] args) {
        int a = 10;
        int b = 5;

        arithmeticOperator(a,b);
        relationalOperator(a,b);
        logicalOperator();
        assignmentOperators(a);
    }

    private static void arithmeticOperator(int a, int b) {
        System.out.println("Arithmetic Operators:");
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a % b));
    }

    private static void relationalOperator(int a, int b) {
        System.out.println("\nRelational Operators:");
        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));
        System.out.println("a > b: " + (a > b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a >= b: " + (a >= b));
        System.out.println("a <= b: " + (a <= b));
    }

    private static void logicalOperator(){
        boolean x=true,y=false;
        System.out.println("===Logical Operators===");
        System.out.println("x && y : " + (x && y));// AND
        System.out.println("x || y : " + (x || y));// OR
        System.out.println("!x     : " + (!x));// NOT
    }

    private static void assignmentOperators(int a){
        System.out.println("===Assignment Operators===");
        int c;
        c=a;
        c = a;
        System.out.println("c = a :" + c);
        c += 5;
        System.out.println("c += 5 : " + c);
        c -=3;
        System.out.println("c -= 3 :" + c);
        c *= 2;
        System.out.println("c *= 2" + c);
        c /= 4;
        System.out.println("c /= 4" + c);
        c %=3;
        System.out.println("c %= 3" + c);
    }
}