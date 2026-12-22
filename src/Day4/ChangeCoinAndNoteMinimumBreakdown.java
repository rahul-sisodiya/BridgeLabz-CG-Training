package Day4;

import java.util.Scanner;

public class ChangeCoinAndNoteMinimumBreakdown {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Paid : Rs ");
        int paid = sc.nextInt();
        System.out.print("Ticket Fare : Rs ");
        int fair = sc.nextInt();

        int change = paid - fair;

        System.out.println("Change Owed : Rs " + change);
        int fiveHundBill = change/500;
        change %= 500;
        int twoHundBill = change/200;
        change %= 200;
        int hundBill = change/100;
        change %= 100;
        int fiftyBill = change/50;
        change %= 50;
        int tenBill = change/10;
        change %= 10;
        int fiveBill = change/5;
        change %= 5;
        int twoCoin = change/2;
        change %= 2;
        int oneCoin = change;


        if(fiveHundBill != 0){
            System.out.print("500x"+fiveHundBill);
        }
        if(twoHundBill != 0){
            System.out.print(" | 200x"+twoHundBill);
        }
        if(hundBill != 0){
            System.out.print(" | 100x"+hundBill);
        }
        if(fiftyBill != 0){
            System.out.print(" | 50x"+fiftyBill);
        }
        if(tenBill != 0){
            System.out.print(" | 10x"+tenBill);
        }
        if(fiveBill != 0){
            System.out.print(" | 5x"+fiveBill);
        }
        if(twoCoin != 0){
            System.out.print(" | 2x"+twoCoin);
        }
        if(oneCoin!=0){
            System.out.print(" | 1x"+oneCoin);
        }
    }
}
