/*
QUESTION 3
A company trackls the fuel consumption of a vehicle over a week's period
*/









public class FuelConsumptionAnalysis {
    public static void main(String[] args) {
        double[] fuelConsumption = new double[7];
        fuelConsumption[0] = 12.5;
        fuelConsumption[1] = 22.0;
        fuelConsumption[2] = 8.4;
        fuelConsumption[3] = 18.6;
        fuelConsumption[4] = 25.3;
        fuelConsumption[5] = 9.8;
        fuelConsumption[6] = 15.0;



        double totalFuelConsumption = 0;
        double averageFuelConsumption = 0;
        int countHigh = 0;
        int countNormal = 0;
        int countLow = 0;
        double peakFuel = fuelConsumption[0];
        int peakDay = 0;

        int i = 0;
        while(i < fuelConsumption.length) {
            if (fuelConsumption[i] > 20) {
                System.out.printf("Day %d: Fuel consumed: %.2f (High)%n", i + 1, fuelConsumption[i]);
                countHigh += 1;
                if (fuelConsumption[i] > peakFuel) {
                    peakFuel = fuelConsumption[i];
                    peakDay = i;
                }
            } else if(fuelConsumption[i] >= 10 && fuelConsumption[i] <= 20) {
                System.out.printf("Day %d: Fuel consumed: %.2f (Normal)%n", i + 1, fuelConsumption[i]);
                countNormal += 1;

            } else{
                System.out.printf("Day %d: Fuel consumed: %.2f (Low)%n", i + 1, fuelConsumption[i]);
                countLow += 1;
            }
            totalFuelConsumption += fuelConsumption[i];
            i++;

        
        }
        averageFuelConsumption = totalFuelConsumption / fuelConsumption.length;

        System.out.printf("============ SUMMARY ============%n" + "Total fuel consumed: %.2f liters%n" + "Average fuel consumed: %.2f liters%n" + "High consumption days: %d%n" + "Normal consumption days: %d%n" + "Low consumption days: %d%n", totalFuelConsumption, averageFuelConsumption, countHigh, countNormal, countLow );
        System.out.printf("Peak consumption day: Day " + (peakDay + 1) + "; Fuel: %.2f%n" , peakFuel);

    }
    
}
