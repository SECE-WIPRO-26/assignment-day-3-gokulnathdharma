package DAY3_ASSESSMENT;

import java.util.Scanner;

public class Q3 {
	public static int even(int n,int[] num) {
		int count=0;
		if(n==0) {
			return 0;
		}
		for(int i=0;i<n;i++) {
			if(num[i]%2!=0) {
				count++;
			}
		}
		return count;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter n: ");
		int n=sc.nextInt();
		int[] arr=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		int result=even(n,arr);
		System.out.println("Result: "+result);
	}
}

