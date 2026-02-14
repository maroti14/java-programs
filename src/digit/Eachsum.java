package digit;

import java.util.Scanner;

public class Eachsum {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter ");
		int a=sc.nextInt();
		
		int sum=0;
		while(a>0) {
			sum=a%10;
			int d=sum+sum;
			System.out.println(d);
			a=a/10;
		}
		
	}
}
