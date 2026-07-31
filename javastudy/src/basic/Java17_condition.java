package basic;

import java.util.Scanner;

public class Java17_condition {

	public static void main(String[] args) {
		// 가정의 전기 사용량(kwh)따라 요금표를 이용하여 전기요금을 계산하는 프로그램
		// 전기요금 계산 기준
		// 사용량 (kwh)					요금
		// 1~100					1kwh - 60원
		// 101~200					처음 100kwh는 60 , 초과분은 1wkh - 125
		// 201이상					처음 100이하 -60 101~200 -125  201이상 190
		
		Scanner sc = new Scanner(System.in);
		System.out.print("전기 사용량 입력(kwh) : ");
		int kwh = sc.nextInt();
		
		int fee;
		
		if(kwh<=100) {
			fee = kwh*60;
		}else if(kwh<=200) {
			fee = 6000 + ((kwh-100)*125);
		}else {
			fee = 6000 + 12500+((kwh-200)*190);
		}
		System.out.print("전기 요금 (원) : "+fee) ;
		

	}

}
