import java.util.*;
public class HarshadNumber
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int n=sc.nextInt();
	    int value=n;
	    int sum=0;
	    while(n>0){
	        int dig=n%10;
	        sum=sum+dig;
	        n/=10;
	    }
	    if(value%sum==0){
	        System.out.print("harshad number");
	 
	    }else
	    System.out.print("not an harshad number");
	    
	}
}
