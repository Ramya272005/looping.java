import java.util.*;
public class BuzzNumber
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int n=sc.nextInt();
	        int dig=n%10;
	        
	    if(n%7==0||dig==7){
	        
	        System.out.print("buzz number");
	 
	    }else
	    System.out.print("not an buzz number");
	    
	}
}
