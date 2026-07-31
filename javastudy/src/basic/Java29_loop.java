package basic;

import java.util.Scanner;

public class Java29_loop {

	public static void main(String[] args) {
//		가계부 프로그램
//
//		수입/지출을 반복 입력받아
//		카테고리별 합계와 잔액을 출력하세요.
//		0을 입력하면 종료
//
//		======= 가계부 =======
//		종류: 1=수입 2=식비 3=교통 4=쇼핑 5=기타
//		(0 입력 시 종료)
//
//		종류 선택: 1
//		금액 입력(원): 3000000
//		✅ 수입 3000000원 추가
//		현재 잔액: 3000000원
//
//		종류 선택: 2
//		금액 입력(원): 150000
//		🍚 식비 150000원 지출
//		현재 잔액: 2850000원
//
//		종류 선택: 3
//		금액 입력(원): 80000
//		🚌 교통비 80000원 지출
//		현재 잔액: 2770000원
//
//		종류 선택: 4
//		금액 입력(원): 250000
//		🛍️ 쇼핑 250000원 지출
//		현재 잔액: 2520000원
//
//		종류 선택: 0
//		================================
//		       최종 가계부 결산
//		================================
//		총 거래 건수: 4건
//		총   수   입: 3000000원
//		--------------------------------
//		식      비: 150000원
//		교  통  비: 80000원
//		쇼      핑: 250000원
//		기      타: 0원
//		총   지   출: 480000원
//		--------------------------------
//		💰 잔  액: 2520000원
//		================================

		int income = 0; // 수입
		int food = 0; // 식비
		int trafee = 0; // 교통비
		int shopping = 0; // 쇼핑
		int etc = 0; // 기타 
		int count = 0; // 거래 건수	
		int menu = 0; // 메뉴 선택 변수
	
		System.out.println("======= 가계부 =======");
		System.out.println("종류: 1=수입 2=식비 3=교통 4=쇼핑 5=기타 0=종료");
		Scanner sc = new Scanner(System.in);		
		while(true) {
			System.out.print("종류 선택 : ");
			menu = sc.nextInt();
			if(menu==0) { // 조건이 만족하면 { }안 break를 실행 후 while을 빠져나간다. 
				break;
			}
			// 메뉴 선택 잘못 했을 때
			if(menu <1 || menu >5) {
				System.out.println("잘못된 선택 입니다.");
				continue; // while로 되돌아 간다. 				
			}
			count++; // count= count+1;			
			System.out.print("금액 입력(원) : ");
			int amount = sc.nextInt();    // 내가 입력 한 금액			
			if(menu==1) {				
				System.out.println("✅ 수입 : "+amount+"원 추가");				
				income = income+ amount;
			}else if(menu==2) {				
				System.out.println("🍚 식비 : "+amount+"원 지출");
				food = food + amount;
			}
			else if(menu==3) {				
				System.out.println("🚌 교통비 : "+amount+"원 지출");
				trafee = trafee + amount;
			}
			else if(menu==4) {				
				System.out.println("🛍️ 쇼핑 : "+amount+"원 지출");
				shopping = shopping + amount;
			}
			else if(menu==5) {				
				System.out.println("🎸 기타 : "+amount+"원 지출");
				etc = etc+ amount;
			}
			int total = food + trafee + shopping + etc; // 지역 변수
			int balance = income - total;               // 지역 변수
			System.out.println("💰 잔액 : "+balance+"원"); // \n 은 줄바꿈

//			switch(menu) {
//			case 1:
//				income += amount;
//				System.out.println("✅ 수입 :"+amount+"원 추가");
//				break;
//			case 2:
//				food += amount;
//				System.out.println("🍚 식비 : "+amount+"원 지출");
//				break;
//			case 3:
//				trafee += amount;
//				System.out.println("🚌 교통비 : "+amount+"원 지출");
//				break;
//			case 4:
//				shopping += amount;
//				System.out.println("🛍️ 쇼핑 : "+amount+"원 지출");
//				break;
//			case 5:
//				etc += amount;
//				System.out.println("🎸 기타 : "+amount+"원 지출");
//				break;
//			}
			
//			int total= food + trafee + shopping + etc; //총 지출액
//			int balance = income - total;              //잔액
//			System.out.println("💰 잔  액 : "+balance+"원");
			
		} //while
		int total = food + trafee + shopping + etc; // 전역 변수
		int balance = income - total;               // 전역 변수

	System.out.println("================================");
	System.out.println("\t  최종 가계부 결산");
	System.out.println("================================");
	
	System.out.println("총 거래 건수: "+count+"건");
	System.out.println("총   수   입: "+income+"원");
	System.out.println("--------------------------------");
	System.out.println("🍚 식  비 : "+food+"원");
	System.out.println("🚌 교통비 : "+trafee+"원");
	System.out.println("🛍️ 쇼  핑 : "+shopping+"원");
	System.out.println("🎸 기  타 : "+etc+"원");
	System.out.println("총  지  출: "+total+"원");
	System.out.println("--------------------------------");
	System.out.println("💰 잔  액: "+balance+"원");
	System.out.println("================================");
		
		
		
	}//main

}//class
