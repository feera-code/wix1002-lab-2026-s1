
import java.util.Random;
public class q8 {
    public static void main(String[] args) {
        Random rand = new Random();

        int n = rand.nextInt(101);
        int count = 0;
        int num = 2;

        System.out.println("n = " + n);
        System.out.println("First" + n + " prime numbers are: ");

        while ( count<n)
        {
            int divisor = 0;
            for ( int i = 2; i< num; i++)
            {
                if ( num%i == 0)
                {
                    divisor++;
                    break;
                }

            }
            if ( divisor == 0)

        }

    
    
    
    
    
    
    
    
    
    }
    
}
