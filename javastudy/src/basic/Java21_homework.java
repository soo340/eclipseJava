package basic;

import java.util.Scanner;

public class Java21_homework {

	public static void main(String[] args) {
		// 인터넷 쇼핑몰 등급 계산기

		// 연간 구매 금액을 입력받아 회원 등급을 출력하세요.
		// 10만원 미만 → 일반 회원
		// 10만원 이상 ~ 30만원 미만 → 실버 회원 (5% 할인)
		// 30만원 이상 ~ 50만원 미만 → 골드 회원 (10% 할인)
		// 50만원 이상 → VIP 회원 (20% 할인)

		Scanner sc = new Scanner(System.in);
		System.out.print("연간 구매 금액(원) :");
		int money = sc.nextInt();
		
		if(money<100000) {
			System.out.println("일반회원");
		}else if(money<300000) {
			System.out.println("실버회원");
			System.out.println("할인율 5%");
		}else if(money<500000) {
			System.out.println("골드회원");
			System.out.println("할인율 10%");
		}else {
			System.out.println("VIP회원");
			System.out.println("할인율 20%");
		}
	}

}
