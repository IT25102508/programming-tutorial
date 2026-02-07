public class Calculator {
    
    
    public int add(int a, int b) {
        int result = a + b;
        return result;
    }
    
   
    public int multiply(int a, int b) {
        int result = a * b;
        return result;
    }
    
   
    public int square(int a) {
        int result = a * a;
        return result;
    }
    
    
    public static void main(String[] args) {
        
        
        Calculator calc = new Calculator();
        
        System.out.println("Calculator Program");
        System.out.println("==================");
        System.out.println();
        
        
        System.out.println("Expression 1: (3 * 4 + 5 * 7)²");
        
       
        int firstPart = calc.multiply(3, 4);
        System.out.println("3 * 4 = " + firstPart);
        
       
        int secondPart = calc.multiply(5, 7);
        System.out.println("5 * 7 = " + secondPart);
        
      
        int sum = calc.add(firstPart, secondPart);
        System.out.println(firstPart + " + " + secondPart + " = " + sum);
        
        
        int answer1 = calc.square(sum);
        System.out.println(sum + "² = " + answer1);
        System.out.println();
        
        
        
        System.out.println("Expression 2: (4 + 7)² + (8 + 3)²");
        
       
        int firstBracket = calc.add(4, 7);
        System.out.println("4 + 7 = " + firstBracket);
        
       
        int firstSquared = calc.square(firstBracket);
        System.out.println(firstBracket + "² = " + firstSquared);
        
      
        int secondBracket = calc.add(8, 3);
        System.out.println("8 + 3 = " + secondBracket);
        
       
        int secondSquared = calc.square(secondBracket);
        System.out.println(secondBracket + "² = " + secondSquared);
        
        
        int answer2 = calc.add(firstSquared, secondSquared);
        System.out.println(firstSquared + " + " + secondSquared + " = " + answer2);
        System.out.println();
        
        
       
        System.out.println("FINAL ANSWERS:");
        System.out.println("Expression 1 = " + answer1);
        System.out.println("Expression 2 = " + answer2);
    }
}