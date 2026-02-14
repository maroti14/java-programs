package digit;

import java.util.Scanner;

public class Odd_digit {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number");
		
		int a=sc.nextInt();
//		int a=13245679;
		int n=0;
		while(a>0) {
			n=a%10;
			if(a%2!=0)
			System.out.println(n);
			a=a/10;
				
			
				
		}
	}

}
