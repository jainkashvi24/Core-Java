package in.co.rays.basics.book;
//avg of odd and even
import java.util.Scanner;
public class Average {
	
	public static void main(String[] args) {
		int n=10;
		int eTotal=0,oTotal=0;
		int evenC=0,oddC=0;
		 while(n!=0){
			if(n%2==0){
				eTotal=eTotal+n;
			    evenC++;
			    }
			else if(n%2!=0){
				oTotal=oTotal+n;
				oddC++;
			    }
				n--;	
		 }
		System.out.println("Even Avg = "+ eTotal/evenC);
		System.out.println("Odd Avg = "+ oTotal/oddC);
		
	}
}
