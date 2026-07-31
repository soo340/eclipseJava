package basic;

import java.util.Scanner;

public class Java28_loop {

	public static void main(String[] args) {
//		12개월 매출을 입력받아
//		총매출, 월평균, 최고/최저 매출 월을 출력하세요.
//
//		=== 월별 매출 입력 ===
//		1월 매출(만원): 320
//		2월 매출(만원): 280
//		3월 매출(만원): 350
//		...
//		12월 매출(만원): 480
//		================================
//		연간 총매출: 4250만원
//		월 평균 매출: 354.2만원
//		최고 매출월: 12월 (480만원) 
//		최저 매출월: 2월 (280만원) 
		
		// 변수 선언
		int sales = 0; // 월별 매출액
		int total = 0; // 총 매출
		int maxMonth = 0; // 최고 매출월
		int minMonth = 0; // 최저 매출월
		int maxSales = Integer.MIN_VALUE; // 최고 매출액 처음 변수 선언시 최댓 값은 최저값을
		int minSales = Integer.MAX_VALUE; // 최저 매출액 최저값에는 최댓값을 먼저 선언한다.
		
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("월별 매출");
		for(int i=1; i<=12; i++) {
			System.out.print(i+"월 매출(만원) : ");
			sales = sc.nextInt();
			total += sales;   // 총매출액 누적 (total = + total + sales; 와 동일)
			
			// 최댓값 월, 금액, 최솟값 월, 금액
			if(sales > maxSales) { 
				maxSales = sales;
				maxMonth = i;
			}
			if(sales < minSales) {
				minSales = sales;
				minMonth = i;
			}
		}
		//월 평균 매출액
		double avgSales = (double)total/12;
		//출력
		System.out.println("연간 총 매출 : "+total+"만원");
		System.out.println("월 평균 매출 : "+avgSales+"만원");
		System.out.println("최고 매출 월 : "+maxMonth+"월"+maxSales+"만원");
		System.out.println("최저 매출 월 : "+minMonth+"월"+minSales+"만원");

	}

}
