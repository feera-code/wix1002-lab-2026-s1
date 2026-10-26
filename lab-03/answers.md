Lab 3 

Question 1 

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num1,num2;
        char operation;
        System.out.print("Enter two integer numbers: ");
        num1 = sc.nextInt();
        num2 = sc.nextInt();
        System.out.print("Enter the operand:  ");
        operation = sc.next().charAt(0);
    
        switch (operation)
        {
            case '+':
            
            System.out.print(num1 + "+" + num2 + "=" + (num1 + num2));
            break;

            case '-':
            System.out.print(num1 + "-" + num2 + "=" + (num1 - num2));
            break;

            case '*':
            System.out.print(num1 + "*" + num2 + "=" + (num1 * num2));
            break;

            case '/':
            System.out.print(num1 + "/" + num2 + "=" + (num1 / num2));
            break;

            case '%':
            System.out.print(num1 + "%" + num2 + "=" + (num1 % num2));
            break;
        }
    }
}

Question 2 

import java.util.Random;

public class Main{
    public static void main(String [] args)
    {
        Random rand = new Random();

        int num = rand.nextInt(5);

        switch (num)
        {
            case '0':
            
            System.out.print(0 + " is zero");
            break;

            case 1:
            System.out.print(1 + " is one");
            break;

            case 2:
            System.out.print(2 + " is four");
            break;

            case 3:
            System.out.print(3 + " is three");
            break;

            case 4:
            System.out.print(4 + " is four");
            break;

            case 5:
            System.out.print(5 + " is five");
            break;
        }
    }
}

Question 3 

import java.util.Scanner;

public class Main{
    public static void main(String[] args)
    {
        Scanner read = new Scanner(System.in);
        System.out.print("Enter sales Volume: ");
        double vol = read.nextDouble();
        double com; 

        if ( vol <= 100 )
        {
            com = 0.05*vol;
            System.out.printf("Commission: %.2f" , com );
        }

        else if ( vol > 100 && vol <= 500 )
        {
            com = 0.075*vol;
            System.out.printf("Commission: %.2f" , com );
        }

        else if ( vol > 500 && vol <= 1000 )
        {
            com = 0.1*vol;
            System.out.printf("Commission: %.2f" , com );
        }

        else
        {
            com = 0.125*vol;
            System.out.printf("Commission: %.2f" , com );
        }
    }
}

Question 4

import java.util.Random;
public class Main{
    public static void main(String[] args)
    {
        Random ran = new Random();

        int num1 = ran.nextInt(6) + 1 ;
        System.out.println("First Player first dice number: " + num1 );
        int num2 = ran.nextInt(6) + 1 ;
        System.out.println("First Player second dice number: " + num2 );
        int total1 = num1 + num2;
        System.out.println("First Player total scores: " + total1);

        int num3 = ran.nextInt(6) + 1 ;
        System.out.println("First Player first dice number: " + num3 );
        int num4 = ran.nextInt(6) + 1 ;
        System.out.println("Second Player second dice number: " + num4 );
        int total2 = num3 + num4;
        System.out.println("Second Player total scores: " + total2);
        
        if ( total1 > total2)
        {
            System.out.println("First player wins !");
        }
        else if ( total2 > total1)
        {
            System.out.println("Second player wins !");
        }
        else
        {
            System.out.println("Tie");
        }
    


    } 
}

Question 5 

import java.util.Scanner;

public class Main
{
    public static void main(String [] args)
    {
        Scanner read = new Scanner(System.in);
        System.out.println("Enter values for : ");
        System.out.print("Enter values for a : ");
        double a = read.nextDouble();
        System.out.print("Enter values for b : ");
        double b = read.nextDouble();
        System.out.print("Enter values for c : ");
        double c = read.nextDouble();
        System.out.print("Enter values for d : ");
        double d = read.nextDouble();
        System.out.print("Enter values for e : ");
        double e = read.nextDouble();
        System.out.print("Enter values for f : ");
        double f = read.nextDouble();

        if ((a*d)-(b*c) == 0)
        {
            System.out.println("The equation has no solution");
        }
        else{
        double x = (e*d-b*f)/(a*d-b*c);
        double y=(a*f-e*c)/(a*d-b*c);

        System.out.println("x = " + x);
        System.out.println("y = " + y);
        }
    }
}

Question 6 

import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner read = new Scanner(System.in);
        System.out.print("Enter circle radius: ");
        double r = read.nextDouble();

        System.out.print("Enter Coordinate x: ");
        double x = read.nextDouble();
        System.out.print("Enter coordinate y: ");
        double y = read.nextDouble();
        

        if ( ((x*x) + (y*y)) <= (r*r))
        {
            System.out.println("The point is inside the circle");
        }
        else
        {
            System.out.println("The point is outside the circle");
        }
    }
}



