package practice;

import java.util.Scanner;

public class Practice04 {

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
		
		int menu=0; // 종류
		int count=0; // 거래건수
		int in=0; //수입
		int food=0; //식비
		int trafee=0; //교통비
		int shopping=0; //쇼핑
		int etc=0; //기타
		int out=0; //총 지출
		int balance=0; //잔액
		int amount=0; //금액 입력
		
		
		
		System.out.println("======= 가계부 =======");
		System.out.println("종류: 1=수입 2=식비 3=교통 4=쇼핑 5=기타 0=종료");
		while(true) {
			System.out.print("종류 선택 : ");
			Scanner sc = new Scanner(System.in);
			menu = sc.nextInt();
			if(menu==0) {
				break;
			}
			if(menu<1||menu>5) {
				System.out.println("0~5까지 선택해 주세요");
				continue;
			}
			count++;
			
			if(menu==1) {
				System.out.print("✅ 수입 : ");
				amount= sc.nextInt();
				in = in+amount;
				System.out.println("✅ 수입 합계: "+in+"원");
			}
			if(menu==2) {
				System.out.print("🍚 식비 : ");
				amount= sc.nextInt();
				food = food+amount;
				System.out.println("🍚 식비 합계: "+food+"원");
			}
			if(menu==3) {
				System.out.print("🚌 교통비 : ");
				amount= sc.nextInt();
				trafee = trafee+amount;
				System.out.println("🚌 교통비 합계: "+trafee+"원");
			}
			if(menu==4) {
				System.out.print("🛍️ 쇼핑 : ");
				amount= sc.nextInt();
				shopping = shopping+amount;
				System.out.println("🛍️ 쇼핑 합계: "+shopping+"원");
			}
			if(menu==5) {
				System.out.print("🎸 기타 : ");
				amount= sc.nextInt();
				etc = etc+amount;
				System.out.println("🎸 기타 합계: "+etc+"원");
			}
			out = food+trafee+shopping+etc;
			balance = in-out;
			
			System.out.println("💰 잔  액 : "+balance+"원");
			
		}//while
		
		System.out.println("================================");
		System.out.println("최종 가계부 결산");
		System.out.println("================================");
		System.out.println("총 거래 건수: "+count);
		System.out.println("총   수   입: "+in+"원");
		System.out.println("--------------------------------");
		System.out.println("식      비: "+food+"원");
		System.out.println("교  통  비: "+trafee+"원");
		System.out.println("쇼      핑: "+shopping+"원");
		System.out.println("기      타: "+etc+"원");
		System.out.println("총   지   출: "+out+"원");
		System.out.println("--------------------------------");
		System.out.println("💰 잔  액: "+balance+"원");
		System.out.println("================================");
		
		
		
		

	}

}
