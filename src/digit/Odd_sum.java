package digit;

public class Odd_sum {
	public static void main(String[] args) {
		
		int sum=0;
		int b;
		
		for(int a=1;a<=20;a++) {
			if(a%3==0) {
				sum=sum+a;
				System.out.println(sum);
			}
		}
	}

}
