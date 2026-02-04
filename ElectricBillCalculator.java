/*
QUESTION 1
first you need to calculate the base cost for each appliance
the cost per hour is 0.20
now we need to multiply this by the number of hours an appliance was used
now there are also a numer of appliances so you need to calculate the cost for each appliance
if an appliance exceeds 100 kwh in a month then there is a 15% surcharge added to the calculated original cost
for every appliance, a detaild line should be printed showing the appliance number, the kwh used and the final cost(with a flag of there was a surcharge added to it)
and then there should be a total consumption and a total cost
*/


import java.util.Scanner;



public class ElectricBillCalculator {
    public static final double cost_per_kwh = 0.20;
    public static void main(String args[]) {
        Scanner sc =  new Scanner(System.in);
        double totalCost = 0;
        double totalKwh = 0;
        System.out.print("Enter the number of appliances you use: ");
        int n = sc.nextInt();
        

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter Kwh used for appliance " + i + ": ");
            double kwhUsed = sc.nextDouble();
            double actualCost = kwhUsed * cost_per_kwh;
            double finalCost;
            double surchargeCost = 0;

            if (kwhUsed > 100) {
                surchargeCost = actualCost * 0.15;
                finalCost = actualCost + surchargeCost;
                totalCost += finalCost;
                totalKwh += kwhUsed;

    
            } else {
                finalCost = actualCost;
                totalCost += finalCost;
                totalKwh += kwhUsed;

            }



            System.out.println("Appliance number: " + i + "; Kwh used: " + kwhUsed + "; Final cost: GHS " + finalCost + "\nA surcharge of GHS " + surchargeCost +  " was appiled to this appliance." );


           
            
        } 


        System.out.printf("Total Consumption: %.2f%n", totalKwh);
        System.out.printf("Total Cost: GHS %.2f%n", totalCost);


    }
}