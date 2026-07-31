package basic;

import java.util.Scanner;

public class Java18_condition {

	public static void main(String[] args) {
		// 주차 시간(분)을 입력받아 요금을 계산하시오
		// 30분 이하 - 무료
		// 30분 ~ 1시간 이하 1000원
		// 1시간 초과 ~ 2시간 이하 - 2000
		// 2시간 초과 3000 + 초과 1시간당 1000원추가
		// Math.ceil() : 올림, 객체생성 없이 사용 가능
		
		//System.out.println("1.0올림 : "+Math.ceil(1.1));
		
		Scanner sc = new Scanner(System.in);
		System.out.print("주차 시간 입력(분) : ");
		int min = sc.nextInt();
		
		int fee;  // int fee = 0;
	
		
		if(min<=30) {
			fee = 0;
		}else if(min<=60) {
			fee = 1000;
		}else if(min<=120) {
			fee = 2000;
		}else {
			int overtime = (int)Math.ceil((min-120)/60.0); //int overtime = (int)Math.ceil(min-120)/60;
			fee = 3000 + (overtime*1000);
		}
		
		System.out.println("주차요금 : "+fee+"원");
		
		
		
		
	}

}
