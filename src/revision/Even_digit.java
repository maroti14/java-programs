package revision;

import java.util.Scanner;

public class Even_digit {
	int a;
	int n=0;
	void add() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		a=sc.nextInt();
		while(a>0) {	
			n=a%10;
			if(a%2==0)
				System.out.println(n);
			a=a/10;	
		}
		
	}
	public static void main(String[] args) {
		Even_digit a1=new Even_digit();
		a1.add();
	}

}
