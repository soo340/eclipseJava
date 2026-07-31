package basic;

import java.util.Scanner;

public class Java15_condition {

	public static void main(String[] args) {
		// 키보드로 정수값을 입력받아 홀수인지 짝수인지 판별
		// 숫자입력 : 7
		// 홀수 입니다.
		// 입력값을 2로 나눠서 나머지가 1,0 인지 구한다.
		
		Scanner sc = new Scanner(System.in);
		System.out.print("숫자입력 : ");
		int nember = sc.nextInt();
		int result = nember%2;
		if(result==0) {
			System.out.println("짝수입니다.");
		}else {
			System.out.println("홀수입니다.");
		}
		
		// 입력값이 3의 배수이면 "배수입니다", 그렇지 않을 경우 "배수가 아닙니다" 출력하시오
		// 입력값 : b
		
		int result2 = nember%3;
		if(result2==0) {
			System.out.println("배수입니다");
		}else {
			System.out.println("배수가 아닙니다.");
		}
		
		// 입력값이 양수인지 아닌지 판단하시오
		
		if(nember > 0) {
			System.out.println("양수");
		}else {
			System.out.println("음수");
		}
		
		

	}

}
