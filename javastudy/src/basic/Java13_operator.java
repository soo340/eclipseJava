package basic;

import java.util.Scanner;

public class Java13_operator {

	public static void main(String[] args) {
		// 주문금액이 3만원 이상이고(and) 회원이면 무료배송 여부 판단

		Scanner sc = new Scanner(System.in);
		System.out.println("무료배송 여부 판단");
		System.out.println();
		
		
		System.out.print("주문 금액(원) : ");
		int price = sc.nextInt();
		System.out.print("회원여부(1=회원, 0=비회원) : ");
		int member = sc.nextInt();
		
		//boolean result = price >=30000 && member ==1 ; // 주문금액이 3만원 이상이고(and) 회원이면 무료배송 여부 판단
		boolean result = price >=30000 || member ==1 ; // 주문금액이 3만원 이상이거나(or) 회원이면 무료배송 여부 판단
		System.out.println("무료배송 여부 : "+result);
		System.out.println();
		
		// 이벤트 당첨 조건	
		System.out.println("이벤트 당첨 여부");
		System.out.println();
		System.out.print("회원여부(1=회원, 0=비회원) : ");
		member = sc.nextInt();
		System.out.print("구매금액(원) : ");
		price = sc.nextInt();
		System.out.print("쿠폰보유(1:있음, 0:없음)");
		int coupon = sc.nextInt();
		
		boolean isMember = (member == 1);
		boolean hasCoupon = (coupon == 1);
		
		// 회원이고 (5만원 이상이거나 쿠폰 보유)
		
		boolean isWin = isMember && (price >=50000 || hasCoupon ) ;
		System.out.print("이벤트 당첨여부 : "+isWin);
		
		
		
		
				
		
	}

}
