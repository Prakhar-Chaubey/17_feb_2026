import java.util.Scanner;

class OddEven{
    public static void main(String[] args){
        Scanner abc = new Scanner(System.in);
        System.out.println("Enter the number you want to check :");
        int x = abc.nextInt();

        if(x>0)
        {
            if(x%2==0)
            {
                System.out.println("The Given number is even number");
            }
            else
            {
                System.out.println("The Given number is odd");
            }
        }
       else if(x==0)
        {
        System.out.println("The given number is zero");
        }
       else
        {
        System.out.println("The given number is negative number");
        }
    }
}
