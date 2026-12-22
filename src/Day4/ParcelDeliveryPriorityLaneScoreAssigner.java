package Day4;

import java.util.Scanner;

public class ParcelDeliveryPriorityLaneScoreAssigner {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Is the parcel fragile? (true/false): ");
        boolean isFragile = scanner.nextBoolean();

        System.out.print("Is the parcel perishable? (true/false): ");
        boolean isPerishable = scanner.nextBoolean();

        System.out.print("Is the parcel express? (true/false): ");
        boolean isExpress = scanner.nextBoolean();

        System.out.print("Enter distance in km: ");
        int distanceKm = scanner.nextInt();

        int score = 0;
        if (isFragile) score += 40;
        if (isPerishable) score += 50;
        if (isExpress) score += 30;
        if (distanceKm > 200) score += 20;

        String tier;
        if (score >= 80) {
            tier = "Tier-1 Urgent";
        } else if (score >= 40) {
            tier = "Tier-2 Fast";
        } else {
            tier = "Tier-3 Standard";
        }

        System.out.println("\nPriority Score: " + score + " | Tier: " + tier);
    }
}
