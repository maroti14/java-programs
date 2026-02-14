package digit;

import java.util.Scanner;

public class s {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		int a=sc.nextInt();
		int n;
		int sum=0;
		while(a>0) {
			n=a%10;
			sum=sum+n;
			System.out.println("sum-->"+sum);
			a=a/10;
			
		}
		
	}

}
