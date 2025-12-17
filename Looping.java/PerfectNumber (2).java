import java.util.*;
public class PerfectNumber
{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0;
        while(n>0){
            int dig=n%10;
            sum+=dig;
            n/=10;
        }
        if(sum==9){
            System.out.print("Neon number");
        }else
        System.out.print(" not an Neon number");
        
            }
        }
           
        