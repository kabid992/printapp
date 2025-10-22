public class PrinterApp {
    public static void main(String[] args) {
        String creator;
        int number1;
        int number2;
        int multiplication;
        int addition;
        double division;
        int subtraction;
        // Print “Printer App” to the console

        System.out.println("Printer App");
        System.out.print("This app is made by: ");
        creator = "Your Name";
        System.out.println(creator);
        // Declare two numeric variables
        number1 = 5;  
        number2 = 2;  
        System.out.println("The value of number1 is " + number1);
        System.out.println("The value of number2 is " + number2);
        multiplication = number1 * number2;
        System.out.println(number1 + " * " + number2 + " = " + multiplication);
        addition = number1 + number2;
        System.out.println(number1 + " + " + number2 + " = " + addition);
        subtraction = number1 - number2;
        System.out.println(number1 + " - " + number2 + " = " + subtraction);
        // Division
        division = (double) number1 / number2; 
        System.out.println(number1 + " / " + number2 + " = " + division);
        
        
    }
}


