import java.util.Scanner;
import java.math.BigInteger;
 public class Main {
     public static void main (String [] args){
         Scanner sc= new Scanner (System.in);
         System.out.print ("Upiši neki broj: ");
         long broj= sc.nextInt();
         BigInteger n=BigInteger.ONE;
         while (broj>=1){

             n = n.multiply(BigInteger.valueOf(broj));
             broj= broj-1;

         }
             System.out.println("Faktorijel upisanog broja je " + n);

         }

     }

