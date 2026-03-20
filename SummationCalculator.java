import java.util.Scanner;
public class SummationCalculator{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the number(m): ");
    int m = sc.nextInt();
    

   int sum = 0;
   int i = 1;

  while(i <= m){
  sum += i;
  i++;
  }

  System.out.println("The sum of 1 to " + m + " results: " + sum);
  
  sc.close();
  }
}