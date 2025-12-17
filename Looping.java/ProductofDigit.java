import java.util.*;
public class ProductofDigit
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int n=sc.nextInt();
	    int product=1;
	    while(n>0){
	        int dig=n%10;
	        product=product*dig;                                                     
	       n/=10;
	    }
		System.out.println(product);
	}
}
