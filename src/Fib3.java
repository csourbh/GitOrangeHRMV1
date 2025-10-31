import java.util.Scanner;

public class Fib3 {

	public static void main(String[] args) {
		// TODO Program to print the Fibonacci Series.
		
		Scanner  sc =new Scanner(System.in);
		System.out.println("Enter a number : ");
		
		int n = sc.nextInt();
		int a = 0, b=1;
		System.out.println("Fibonacci: " + n + "terms:");
		for (int i =1;i<=n; i++) {System.out.println(a + "" );
				int next = a+b;
				a=b;	
				b=next;
	}
	sc.close();
	
	}

}
