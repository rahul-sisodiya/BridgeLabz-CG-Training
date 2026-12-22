package Day4;

import java.util.Scanner;

public class TrainArrivalTimeAdditionWithDayWrap {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Departure(HH:MM) : ");
        String departure = sc.nextLine();
        if(departure.charAt(3)!=':' && departure.length() != 5) {
            System.out.println("Wrong input");
        }
        int hrs = Integer.parseInt(departure.substring(0,2));
        int mts = Integer.parseInt(departure.substring(3));
        System.out.print("Travel Duration : ");
        int duration = sc.nextInt();

        int time = hrs*60 + mts;
        int totalTime = time+duration;
        int days = totalTime / (24*60);
        totalTime %= (24*60);

        hrs = totalTime/60;
        mts = totalTime%60;

        System.out.print("Arrival Time : "+ ((hrs<10)?"0":"")+ hrs +":"+((mts<10)?"0":"")+mts +"(+"+days+" day)");

    }
}
