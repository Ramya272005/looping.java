import java.util.*;
public class Armstrong
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int n=sc.nextInt();
	    int original=n;
	    int sum=0;
	    while(n>0){
	        int dig=n%10;
	        sum=sum+(dig*dig*dig);                                                     
	       n/=10;
	    }
	    if(original==sum){
	System.out.println("Armstrong");
	}else
	System.out.println(" not Armstrong");
	
}
}