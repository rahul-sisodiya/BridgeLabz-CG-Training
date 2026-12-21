package Day3;

import java.util.Scanner;

public class UniversityEndingScoreAndHonorsStandingConverterScenario {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int marks1 = sc.nextInt();
        if(!checkInput(marks1)){
            System.out.println("WrongInput");return;
        }
        int marks2 = sc.nextInt();
        if(!checkInput(marks2)){
            System.out.println("WrongInput");return;
        }
        int marks3 = sc.nextInt();
        if(!checkInput(marks3)){
            System.out.println("WrongInput");return;
        }


        double percentage = (marks1+marks2+marks3)/3.0;
        percentage = Math.round((percentage * 100)/100);

        double score = percentage/10.0;
        score = Math.round((score*100)/100);

        String standing;

        if (marks1 < 40 || marks2 < 40 || marks3 < 40) {
            standing = "Fail";
        }
        else if (score >= 8.5 && marks1 >= 50 && marks2 >= 50 && marks3 >= 50) {
            standing = "First Division with Distinction";
        }
        else if (score >= 6.0) {
            standing = "First Division";
        }
        else if (score >= 4.0) {
            standing = "Pass";
        }
        else {
            standing = "Fail";
        }

        System.out.println("Percentage: " + percentage + "% | Score: "
                + score + "/10 | Standing: " + standing);



    }

    public static boolean checkInput(int n){
        if(n<0 || n>100) return false;
        return true;
    }
}
