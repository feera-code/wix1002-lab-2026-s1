Question 1 

import java.util.Scanner;
public class Main{
    public static void main(String [] args)
    {
        Scanner read = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int num = read.nextInt();
        System.out.print("The factors are: ");

        for ( int i = 1 ; i <= num; i++ )
        {
            if ( num %i == 0)
            {
                if ( i < 24)
                {
                    System.out.print(i + ",");
                }
                else
                {
                    System.out.print(i);
                }
            }
        }
    }
}

Question 2

import java.util.Scanner;
public class Main{
    public static void main(String [] args)
    {
        Scanner read = new Scanner(System.in);
        System.out.print("Enter an integer n : ");
        int n = read.nextInt(), sum= 0;

        for ( int i = 1 ; i <= n; i++ )
            for ( int j = 1; j <= i; j++ )      
        {
          sum += j;
        }
        System.out.print ("Sum : " +sum);
    }
}

Question 3

import java.util.Scanner;
public class Main{
    public static void main(String [] args)
    {
        Scanner read = new Scanner(System.in);
        System.out.print("Enter a score [negative score to quit] : ");
        int score = read.nextInt();

        int max = 0,min = 0,i=0;
        double average,standard,SumSquare=0,sum=0;
   

        while ( score >= 0)
        {
            
        if (i == 0  )
        {
             min = score;
             max = score;
        }
        else if ( score > max )
        {
            max = score;
        }
        else if ( score < min)
        {
            min = score;
        }
            
        i++;
        sum += score;
        average = sum/i;
        SumSquare = SumSquare + (score * score);
            
        System.out.print("Enter a score [negative score to quit] : ");
        score = read.nextInt();
        }
        average = sum/i;
        standard = Math.sqrt((SumSquare - ((sum * sum) / i))
                        / (i - 1));

        System.out.println("Minimum : " + min);
        System.out.println("Maximum : " + max);
        System.out.printf("Average score :  %.2f\n" , average);
        System.out.printf("Standard Deviation : %.2f\n" , standard);
    }
}

Question 4

Question 5

import java.util.Random;
public class Main{
    public static void main(String [] args)
    {
      Random gen = new Random();
      int turn = 1 ,num1,num2,sum1 = 0,sum2 = 0;

      while (sum1 < 100 && sum2 < 100)
        {
            if ( turn == 1)
            {
                System.out.println("Player 1's turn");
                num1 = gen.nextInt(6) + 1;
                System.out.println("Rolled: " + num1);
                sum1 += num1;
                System.out.println("Player 1 total :  " + sum1);
    
                while (num1 == 6 )
                {
                    System.out.println("Player 1's turn");
                    num1 = gen.nextInt(6) + 1;
                    System.out.println("Rolled: " + num1);
                    sum1 += num1;   
                    System.out.println("Player 1 total :  " + sum1);
                }
                if (sum1 >= 100)
                {
                    System.out.println("Player 1 Wins");
                    break ;
                }
                    turn = 2;
            }
            else
            {
                System.out.println("Player 2's turn");
                num2 = gen.nextInt(6) + 1;
                System.out.println("Rolled: " + num2);
                sum2 += num2;
                System.out.println("Player 2 total :  " + sum2);
              
                while (num2 == 6 )
                {
                    System.out.println("Player 2's turn");
                    num2 = gen.nextInt(6) + 1;
                    System.out.println("Rolled: " + num2);
                    sum2 += num2;   
                    System.out.println("Player 2 total :  " + sum2);
                }
                  if (sum2 >= 100)
                {
                    System.out.println("Player 2 Wins");
                    break ;
                }
                turn = 1;
            } 
         }


          
}
}

Question 6

import java.util.Random;
public class Main{
    public static void main(String [] args)
    {
      Random gen = new Random();
        
      int num = gen.nextInt(1000);
      System.out.println("Number : " + num);

      int count = 0;
      int temp = num;

      if ( temp == 0)
      {
      count = 1;
      }

      else
      {
          while ( temp > 0 )
              {
                  count ++;
                  temp /= 10;
              }
      }
     System.out.print("Number of digits: " + count);
}
}

Question 7 


