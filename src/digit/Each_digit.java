package digit;

import java.util.Scanner;

public class Each_digit {
	int a;
	int n=0;
	void add() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter no");
		a=sc.nextInt();
		while(a>0) {
			n=a%10;
			System.out.println(n);
			a=a/10;
		}
	}
	public static void main(String[] args) {
		Each_digit a1=new Each_digit();
		a1.add();
		}

}
