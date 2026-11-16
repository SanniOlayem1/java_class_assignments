import java.util.Scanner;

public class BodyMassIndex {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);

        System.out.println("     Java BMI Calculator    ");
       
        System.out.print("Enter your name: ");
        String myName = myScanner.nextLine();
        
        System.out.print("Enter your age: ");
        int myAge = myScanner.nextInt();

        System.out.print("Enter your weight: ");
        double myWeightInKg = myScanner.nextDouble();
        
        System.out.print("Enter your height: ");
        double myHeightInMeters = myScanner.nextDouble();

         double BMI = myWeightInKg / (myHeightInMeters * myHeightInMeters);
         System.out.printf("Your calculated BMI is: %.2f kg/m^2\n", BMI);
         
         if (BMI < 18.5) {
         System.out.println("Category: Underweight");
         }

         if (BMI >= 18.5 && BMI < 25.0) {
         System.out.println("Category: Normal weight");
         }

         if (BMI >= 25.0 && BMI < 30.0) {
         System.out.println("Category: Overweight");
         }

         if (BMI >= 30.0) {
         System.out.println("Category: Obese");
         }

         
        myScanner.close();
 }
}
