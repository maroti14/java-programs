package digit;

import java.util.Scanner;

public class Sq {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n");
		int n=0;
		int a=sc.nextInt();
		while(a>0) {
			n=a%10;
			int b=n*n;
			if(a%2==0)
			System.out.println(b);
			a=a/10;
				
		}
		
	}

}
