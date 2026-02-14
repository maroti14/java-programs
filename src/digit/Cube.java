package digit;

import java.util.Scanner;
public class Cube {
	int a;
	int n;
	int b;
	
	void aa() {
		a=a;
		n=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		a=sc.nextInt();
		while(a>0) {
			n=a%10;
			b=n*n*n;
			System.out.println(b);
			a=a/10;
			
		}
	}
	
	public static void main(String[] args) {
		 Cube a1= new Cube();
		 a1.aa();
	}

}
