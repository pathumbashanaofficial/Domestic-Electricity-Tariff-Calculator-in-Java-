import java.util.Scanner;

public class Main {

    public static double calcPayment(int peak, int offPeak) {
        
        double peakCharge = 0;

        //peak units charge
        if (peak <= 90) {
            peakCharge += peak * 55.00;  // peak
            
        } else if (peak <= 180) {
            peakCharge += 90 * 55.00 + (peak - 90) * 60.00;
            
        } else {
            peakCharge += 90 * 55.00 + 90 * 60.00 + (peak - 180) * 50.00;
        }

        //offpeak units charge
        if (peak <= 90) {
            peakCharge += peak * 42.00;
            
        } else if (peak <= 180) {
            peakCharge += 90 * 42.00 + (peak - 90) * 100.00;
            
        } else {
            peakCharge += 90 * 42.00 + 90 * 100.00 + (peak - 180) * 75.00;
        }

        return peakCharge;
    }

    public static double calcServiceCharge(int peak, int offPeak) {
        
        int TotalUnits = peak + offPeak;

        if (TotalUnits <= 100) {
            return 550.00;
        } else if (TotalUnits <= 200) {
            return 650.00;
        } else {
            return 1200.00;
        }
    }
 
 public static void testCalcPayment(){ //testing

    assert calcPayment(100, 100) == 100 * 55.00 + 100 * 42.00;
    assert calcPayment(180, 20) == 180 * 55.00 + 20 * 42.00;
    
    assert calcServiceCharge(100, 200) == 1200.00;

}


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the peak units : ");
        int peakUnits = sc.nextInt();

        System.out.print("Enter the offpeak units : ");
        int offPeakUnits = sc.nextInt();

        double EnergyCharge = calcPayment(peakUnits, offPeakUnits);
        double ServiceCharge = calcServiceCharge(peakUnits, offPeakUnits);

        double TotalCharge = EnergyCharge + ServiceCharge;

        System.out.println("The Energy Charge is : " + EnergyCharge);
        System.out.println("The Service Charge is : " + ServiceCharge);
        System.out.println("The Monthly Bill Payment is : " + TotalCharge);
    }
}