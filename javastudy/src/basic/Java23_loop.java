package basic;

import java.util.Scanner;

public class Java23_loop {

	public static void main(String[] args) {
		// 화폐단위 매수 구하기
		// 키보드로 금액을 입력받아 화폐 단위별 매수를 구하시오
		// 5만원, 1만, 5천원, 1천원,5백원, 1백원, 50원, 10원, 5원, 1원
		// 급여 : 176668
		
//		int mok = pay/money;
//		System.out.println("5만원 : "+mok);
//		pay = pay % money;
//		money = 10000;
//		mok = pay / money;
//		System.out.println("1만원 : "+mok);
//		pay = pay % money;
//		money = 5000;
//		mok = pay / money;
//		System.out.println("5천원 : "+mok);
//		pay = pay % money;
//		money= 1000;
//		mok = pay / money;
//		System.out.println("1천원 : "+mok);
//		pay = pay % money;
		
		Scanner sc = new Scanner(System.in);
		System.out.print("급여 : ");
		int pay = sc.nextInt();
		int money = 50000;
		boolean sw = true;
		for(int i=1; i<=10; i++) {
			System.out.print(money+"원 : ");
			int mok = pay / money;
			System.out.println(mok);
			pay = pay % money;
			if(sw) { // 화폐단위를 구한다.
				money = money / 5;
				sw = false;
			}else {
				money = money / 2;
				sw = true;
			}
			
		}
		
		

	}

}
