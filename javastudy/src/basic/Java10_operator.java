package basic;

import java.util.Scanner;

public class Java10_operator {

	public static void main(String[] args) {
		// 항공권 가격(원) : 300000 = a
		// 숙박비(원) : 150000 = b
		// 식비 (원) : 80000 = c
		// 여행 인원수 : 3 = d
		// 전체여행경비는 : 1590000 = e
		// 1인당 지불 금액 : 530000 = f

		Scanner sc = new Scanner(System.in);
		
		System.out.print("항공권 가격(원) : ");
		int a = sc.nextInt();
		System.out.print("숙박비(원) : ");
		int b = sc.nextInt();
		System.out.print("식비(원) : ");
		int c = sc.nextInt();
		System.out.print("인원수(명) : ");
		int d = sc.nextInt();
		
		int e = (a + b + c)* d;
		System.out.println("전체여행경비 : "+e+"원");
		
		int f = e/d;
		System.out.println("1인당 지불 금액 : "+f+"원");
		
		
		
		
	}

}
