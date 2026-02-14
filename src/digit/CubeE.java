package digit;

import java.util.Scanner;

public class CubeE {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=0;
		System.out.println("e");
		int a=sc.nextInt();
		while(a>0) {
			n=a%10;
			int b=n*n*n;
			System.out.println(b);
			a=a/10;
		}
	}

}
