package basic;

import java.util.Scanner;

public class Java08_operator{

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("물건 가격 입력 : ");
		int price = sc.nextInt();
		System.out.print("구매수량 입력 : ");
		int count = sc.nextInt();
		System.out.print("낸 금액 입력 : ");
		int pay = sc.nextInt();
		
		int change = pay-price*count;
		
		System.out.print("거스름 돈 : "); // System.out.println("거스름 돈 : (price*count-pay;));
		System.out.println(change);
		
		
		
	}

}
