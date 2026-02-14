package digit;

import java.util.Scanner;

public class Sum_even {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		
		int a=sc.nextInt();
		int sum=0;
//		int b;
		
		while(a>0) {
			if(a%2==0)
			sum=a%10;
			int b=sum+a;
			a=a/10;
			System.out.println(b);
			
			
//				System.out.println(b);
			
		}
		
		
	}

}
