package DAY3_ASSESSMENT;

import java.util.Scanner;

public class Q1 {
	
	public static int exactly(int n,int m) {
		if(n==0 && m==0) return 3;
		return (n%m==0)? 2:1;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter m:");
		int n=sc.nextInt();
		System.out.println("Enter n:");
		int m=sc.nextInt();
		
		int result=exactly(n,m);
		System.out.println("Result: "+result);
		

	}

}
