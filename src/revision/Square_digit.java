package revision;

import java.util.Scanner;

public class Square_digit {
	int a;
	int n=0;
	void add() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		a=sc.nextInt();
		
		while(a>0) {
			n=a%10;
			int b=n*n;
			System.out.println(b);
			a=a/10;
		}
	}
	public static void main(String[] args) {
		Square_digit a1=new Square_digit();
		a1.add();
		}

}
