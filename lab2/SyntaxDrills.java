public class SyntaxDrills {
    public static void main(String[] args) {
        
        int validAge = 20;
        int _score = 100;
        int $money = 50;
        
        int score = 10;
        int Score = 20;
        int SCORE = 30;
        System.out.println("Case Sensitivity: " + score + ", " + Score + ", " + SCORE);

        final int MAX_LIVES = 3;

        float myFloatFixed = 10.5f;

        char c = 'A';
        String s = "A";

        int a = 10;
        int b = 3;
        double result = a / b;
        System.out.println("Truncation: " + result);

        byte myByte = 50;
        long myLong = myByte; 
        System.out.println("Widening: " + myLong);

        double d = 9.99;
        int narrowed = (int) d; 
        System.out.println("Narrowing: " + narrowed);

        int checkOdd = 157;
        int remainder = checkOdd % 2;
        System.out.println("Modulus: " + remainder);

        System.out.println("1\t2\t3\n4\t5\t6\n7\t8\t9");

        int[] myArray = new int[3];

        int[] favNumbers = {7, 13, 21, 42, 99};
        System.out.println("First: " + favNumbers[0]);
        System.out.println("Last: " + favNumbers[favNumbers.length - 1]);
    }
}