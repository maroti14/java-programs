package digit;

public class D7_sum_normal {
	public static void main(String[] args) {
		int sum=0;
		
		int a=35;
		do {
			if(a%2!=0) {
				sum=sum+a;
				System.out.println("sum-->"+sum);
			}
				
			a++;
		

			}while(a<=75);
		System.out.println(sum);
	}
	
	

}

