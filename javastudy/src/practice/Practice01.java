package practice;

import java.util.Scanner;

public class Practice01 {

	public static void main(String[] args) {
		// 사람은 3명
		// 비행기 값은 30만, 식비는 15만, 숙박비는 20만, 그외 기타12만원
		// 총 요금은 얼마이며, 각 얼마씩 내야하는가?
		
		
		int people = 3;
		int air = 300000;
		int food = 150000;
		int hotel = 210000;
		int etc = 120000;
		int tot = air+food+hotel+etc;
		int price = tot/people;
				
		System.out.println("비행기 요금 : "+air+"원");
		System.out.println("식비 : "+food+"원");
		System.out.println("숙박비 : "+hotel+"원");
		System.out.println("기타 : "+etc+"원");
		System.out.println();
		
		System.out.println("여행 총 경비 : "+tot+"원");
		System.out.println("인당 요금 : "+price+"원");
		
		
		
		
		
		

	}

}
