package digit;

import java.util.Scanner;

public class Divisible {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		int a=sc.nextInt();
		
		int n=0;
		while(a>0) {
			if(a%7==0)
			n=a%10;
			System.out.println(n);
			a=a/10;
			
				
		}
	}

}
