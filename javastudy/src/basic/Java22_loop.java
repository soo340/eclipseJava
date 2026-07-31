package basic;

import java.util.Scanner;

public class Java22_loop {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int osum=0; //홀수의 합
		int ocount=0; // 홀수의 갯수
		int esum=0; // 짝수의 합
		int ecount=0; // 짝수의 갯수
		int result=0;  // 뺀값
		
		for(int i=1; i<=10; i++) {
			System.out.print("정수 입력 : ");
			int num = sc.nextInt();
			if(num%2 !=0) {
				osum = osum + num; // 홀수의 합. osum +=num
				ocount++; // 홀수의 갯수  ocount +=1
				
			}
			if(num%2 ==0) {
				esum = esum + num;
				ecount++ ;
				
			}
		}
		result = esum - osum;
		System.out.println("홀수의 합 : "+osum);
		System.out.println("홀수의 갯수 : "+ocount);
		System.out.println("짝수의 합 : "+esum);
		System.out.println("짝수의 갯수 : "+ecount);
		System.out.println("짝수의 합-홀수의 합"+result);

	}

}
