import java.util.Scanner;

public class Receipt {
   public static void main(String[] args) {
     Scanner myScanner = new Scanner(System.in);
 
     System.out.println("                Receipt     ");
     System.out.println("    15/03/2024      02:00   ");
     System.out.print("Login, enter your name:");
     String cashierName = myScanner.nextLine();
     System.out.print("Enter your registration number:");
     String registrationNumber = myScanner.nextLine();
     System.out.printf("Cashier:  %s  Reg No:  %s\n", cashierName, registrationNumber     );
     System.out.println("--------------------------------------------------------------------------");
 
     double organicBananaUnitPrice = 3D;
     System.out.print("Enter the quantity of Organic bananas:    ");
     int organicBananaQuantity = myScanner.nextInt();
     double organicBananaSubTotal = organicBananaUnitPrice * organicBananaQuantity;
     System.out.printf("%d Organic Bananas (PLU 4011) -                                      $%.0f\n", organicBananaQuantity, organicBananaSubTotal);
     double wholeWheatBreadUnitPrice =  8D;
     System.out.print("Enter the quantity of Whole Wheat Breads: ");
     int wholeWheatBreadQuantity = myScanner.nextInt();
  
     double wholeWheatBreadSubTotal = wholeWheatBreadUnitPrice * wholeWheatBreadQuantity;
     System.out.printf("%d Whole Wheat Bread -                                               $%.0f\n", wholeWheatBreadQuantity, wholeWheatBreadSubTotal);
  
     double gallonOfMilkUnitPrice =  2D;
     System.out.print("Enter the quantity Gallon of Milk:        ");
     int gallonOfMilkQuantity = myScanner.nextInt();
 
     double gallonOfMilkSubTotal = gallonOfMilkUnitPrice * gallonOfMilkQuantity;
     System.out.printf("%d Gallon of Milk -                                                  $%.0f\n", gallonOfMilkQuantity, gallonOfMilkSubTotal);

     double freshGroundCoffeeUnitPrice =  10D;
     System.out.print("Enter the quantity of Fresh Ground Coffee:");
     int freshGroundCoffeeQuantity = myScanner.nextInt();

     double freshGroundCoffeeSubTotal = freshGroundCoffeeUnitPrice * freshGroundCoffeeQuantity;
     System.out.printf("%d Fresh Ground Coffees -                                            $%.0f\n", freshGroundCoffeeQuantity, freshGroundCoffeeSubTotal);

     double loyaltySavingsCard = -4D;
     System.out.printf("Loyalty Savings Card -                                              $%.0f\n", loyaltySavingsCard);
     System.out.println("--------------------------------------------------------------------------");

     double subTotal = organicBananaSubTotal + wholeWheatBreadSubTotal + gallonOfMilkSubTotal + freshGroundCoffeeSubTotal;
     System.out.printf("Subtotal -                                                          $%.2f\n", subTotal);


     double taxPercentage = 0.5 / 100;
     double totalTax = (taxPercentage * subTotal);
     System.out.printf("Tax (0.5%%) -                                                        $%.2f\n", totalTax);

     double totalAmountPaid = subTotal + totalTax + loyaltySavingsCard;
     System.out.printf("Amount Paid -                                                       $%.2f\n", totalAmountPaid);

     System.out.println("--------------------------------------------------------------------------");
  
     System.out.println("Card:                                                              ....4892");

     System.out.println("Type:                                                                 Debit");

     System.out.println("Entry:                                                                 Chip");

     System.out.println("Time:                                             10/10/2025,    18:30:2025");

     System.out.println("Ref:                                                            AUTH-998877");

     System.out.println("Status:                                                            Approved");


     myScanner.close();
    }
}

