package Day3;

import java.util.Scanner;

public class WaterSupplyMeterTieredCommercialBillScenario {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int usage = sc.nextInt();
        double bill;

        if (usage <= 20) {
            bill = usage * 15;
        }
        else if (usage <= 50) {
            bill = 20 * 15 + (usage - 20) * 28;
        }
        else {
            bill = 20 * 15 + 30 * 28 + (usage - 50) * 42;
        }

        if (usage < 15) {
            bill = bill - 100;
        }
        else if (usage > 60) {
            bill = bill + (bill * 12 / 100);
        }

        System.out.println("Final Bill: Rs " + bill);

    }
}
