import java.util.Scanner;
import java.util.Random;

public class Main{
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the number of random integers to generate: ");
    int n = sc.nextInt();
    Random rand = new Random();
    System.out.println("Enter Principal amount: ");
    double principal = sc.nextDouble();
    System.out.println("Enter Rate of Interest: ");
    double rate = sc.nextDouble();
    System.out.println("Enter Time in months: ");
    int time = sc.nextInt();
    double sumOfInterest = 0;
    double unpaidBalance = principal;
    
    System.out.println("month / tMonthly Payment /tPrinciple /tInterest //tUnpaid balance /tTotal Interest");

        for(int n =1; n <=time; n++)
        {
            double a = i/1200;
            double M = (principal * a) / (1 - Math.pow(1 + a, -time));
            double C = M - (M * ( Math.pow(1 + a, -n)));





    }


    }
}