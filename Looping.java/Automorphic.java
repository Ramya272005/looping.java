import java.util.*;
public class Automorphic
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int n=sc.nextInt();
	        int sqr=n*n;
	        int temp=n;
	        int count=0;
	        while(temp!=0){
	            count++;
	            temp/=10;
	            
	        }
	        int pow=1;
	        for(int i=1;i<=count;i++){
	            pow=pow*10;
	        }
	        if(sqr%pow==n){
	            System.out.println("Automorphic number");
	        }else
	        System.out.println(" not an Automorphic number");
	    
	}
}
